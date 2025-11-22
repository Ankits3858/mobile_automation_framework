package com.tmb.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.*;

public class ExcelUtils {

    private Workbook workbook;
    private Sheet sheet;
    private String filePath;

    public ExcelUtils(String filePath, String sheetName) throws IOException {
        this.filePath = filePath;
        FileInputStream fis = new FileInputStream(filePath);
        this.workbook = new XSSFWorkbook(fis);
        this.sheet = workbook.getSheet(sheetName);
        fis.close();
    }

    public int getRowCount() {
        return sheet.getLastRowNum() + 1;
    }

    public int getColumnCount() {
        return sheet.getRow(0).getLastCellNum();
    }

    public String getCellData(int rowNum, int colNum) {
        Cell cell = sheet.getRow(rowNum).getCell(colNum);
        return getCellValueAsString(cell);
    }

    public String getCellData(int rowNum, String columnName) {
        int colNum = getColumnNumber(columnName);
        return getCellData(rowNum, colNum);
    }

    public void setCellData(int rowNum, int colNum, String value) throws IOException {
        Row row = sheet.getRow(rowNum);
        if (row == null) {
            row = sheet.createRow(rowNum);
        }
        Cell cell = row.getCell(colNum);
        if (cell == null) {
            cell = row.createCell(colNum);
        }
        cell.setCellValue(value);
        saveWorkbook();
    }

    public void setCellData(int rowNum, String columnName, String value) throws IOException {
        int colNum = getColumnNumber(columnName);
        setCellData(rowNum, colNum, value);
    }

    public List<Map<String, String>> getAllData() {
        List<Map<String, String>> dataList = new ArrayList<>();
        Row headerRow = sheet.getRow(0);
        
        for (int i = 1; i < getRowCount(); i++) {
            Map<String, String> rowData = new HashMap<>();
            Row row = sheet.getRow(i);
            
            for (int j = 0; j < getColumnCount(); j++) {
                String columnName = getCellValueAsString(headerRow.getCell(j));
                String cellValue = getCellValueAsString(row.getCell(j));
                rowData.put(columnName, cellValue);
            }
            dataList.add(rowData);
        }
        return dataList;
    }

    public Map<String, String> getRowData(int rowNum) {
        Map<String, String> rowData = new HashMap<>();
        Row headerRow = sheet.getRow(0);
        Row dataRow = sheet.getRow(rowNum);
        
        for (int i = 0; i < getColumnCount(); i++) {
            String columnName = getCellValueAsString(headerRow.getCell(i));
            String cellValue = getCellValueAsString(dataRow.getCell(i));
            rowData.put(columnName, cellValue);
        }
        return rowData;
    }

    public List<String> getColumnData(String columnName) {
        List<String> columnData = new ArrayList<>();
        int colNum = getColumnNumber(columnName);
        
        for (int i = 1; i < getRowCount(); i++) {
            columnData.add(getCellData(i, colNum));
        }
        return columnData;
    }

    public void createNewSheet(String sheetName) {
        workbook.createSheet(sheetName);
    }

    public void switchToSheet(String sheetName) {
        this.sheet = workbook.getSheet(sheetName);
    }

    private int getColumnNumber(String columnName) {
        Row headerRow = sheet.getRow(0);
        for (int i = 0; i < headerRow.getLastCellNum(); i++) {
            if (getCellValueAsString(headerRow.getCell(i)).equalsIgnoreCase(columnName)) {
                return i;
            }
        }
        throw new IllegalArgumentException("Column not found: " + columnName);
    }

    private String getCellValueAsString(Cell cell) {
        if (cell == null) {
            return "";
        }
        
        switch (cell.getCellType()) {
            case STRING:
                return cell.getStringCellValue();
            case NUMERIC:
                if (DateUtil.isCellDateFormatted(cell)) {
                    return cell.getDateCellValue().toString();
                }
                return String.valueOf(cell.getNumericCellValue());
            case BOOLEAN:
                return String.valueOf(cell.getBooleanCellValue());
            case FORMULA:
                return cell.getCellFormula();
            default:
                return "";
        }
    }

    private void saveWorkbook() throws IOException {
        FileOutputStream fos = new FileOutputStream(filePath);
        workbook.write(fos);
        fos.close();
    }

    public void close() throws IOException {
        workbook.close();
    }
}
