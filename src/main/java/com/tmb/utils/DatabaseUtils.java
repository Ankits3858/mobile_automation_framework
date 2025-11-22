package com.tmb.utils;

import java.sql.*;
import java.util.*;

public class DatabaseUtils {

    private Connection connection;
    private String dbUrl;
    private String username;
    private String password;

    public DatabaseUtils(String dbUrl, String username, String password) {
        this.dbUrl = dbUrl;
        this.username = username;
        this.password = password;
    }

    public void connect() throws SQLException {
        if (connection == null || connection.isClosed()) {
            connection = DriverManager.getConnection(dbUrl, username, password);
        }
    }

    public void disconnect() throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    public List<Map<String, Object>> executeQuery(String query) throws SQLException {
        connect();
        List<Map<String, Object>> results = new ArrayList<>();
        
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            
            ResultSetMetaData metaData = resultSet.getMetaData();
            int columnCount = metaData.getColumnCount();
            
            while (resultSet.next()) {
                Map<String, Object> row = new HashMap<>();
                for (int i = 1; i <= columnCount; i++) {
                    row.put(metaData.getColumnName(i), resultSet.getObject(i));
                }
                results.add(row);
            }
        }
        return results;
    }

    public int executeUpdate(String query) throws SQLException {
        connect();
        try (Statement statement = connection.createStatement()) {
            return statement.executeUpdate(query);
        }
    }

    public boolean executeInsert(String tableName, Map<String, Object> data) throws SQLException {
        StringBuilder columns = new StringBuilder();
        StringBuilder values = new StringBuilder();
        
        for (String key : data.keySet()) {
            columns.append(key).append(",");
            values.append("?,");
        }
        
        String sql = String.format("INSERT INTO %s (%s) VALUES (%s)",
                tableName,
                columns.substring(0, columns.length() - 1),
                values.substring(0, values.length() - 1));
        
        connect();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            int index = 1;
            for (Object value : data.values()) {
                pstmt.setObject(index++, value);
            }
            return pstmt.executeUpdate() > 0;
        }
    }

    public boolean executeUpdate(String tableName, Map<String, Object> data, String whereClause) throws SQLException {
        StringBuilder setClause = new StringBuilder();
        
        for (String key : data.keySet()) {
            setClause.append(key).append("=?,");
        }
        
        String sql = String.format("UPDATE %s SET %s WHERE %s",
                tableName,
                setClause.substring(0, setClause.length() - 1),
                whereClause);
        
        connect();
        try (PreparedStatement pstmt = connection.prepareStatement(sql)) {
            int index = 1;
            for (Object value : data.values()) {
                pstmt.setObject(index++, value);
            }
            return pstmt.executeUpdate() > 0;
        }
    }

    public boolean executeDelete(String tableName, String whereClause) throws SQLException {
        String sql = String.format("DELETE FROM %s WHERE %s", tableName, whereClause);
        connect();
        try (Statement statement = connection.createStatement()) {
            return statement.executeUpdate(sql) > 0;
        }
    }

    public Object getSingleValue(String query) throws SQLException {
        connect();
        try (Statement statement = connection.createStatement();
             ResultSet resultSet = statement.executeQuery(query)) {
            if (resultSet.next()) {
                return resultSet.getObject(1);
            }
        }
        return null;
    }

    public int getRowCount(String tableName) throws SQLException {
        String query = "SELECT COUNT(*) FROM " + tableName;
        Object count = getSingleValue(query);
        return count != null ? ((Number) count).intValue() : 0;
    }

    public boolean isRecordExists(String tableName, String whereClause) throws SQLException {
        String query = String.format("SELECT COUNT(*) FROM %s WHERE %s", tableName, whereClause);
        Object count = getSingleValue(query);
        return count != null && ((Number) count).intValue() > 0;
    }

    public void executeStoredProcedure(String procedureName, Object... params) throws SQLException {
        connect();
        String placeholders = String.join(",", Collections.nCopies(params.length, "?"));
        String sql = String.format("{CALL %s(%s)}", procedureName, placeholders);
        
        try (CallableStatement cstmt = connection.prepareCall(sql)) {
            for (int i = 0; i < params.length; i++) {
                cstmt.setObject(i + 1, params[i]);
            }
            cstmt.execute();
        }
    }
}
