package com.tmb.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.SerializationFeature;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class JsonUtils {

    private static final ObjectMapper objectMapper = new ObjectMapper()
            .registerModule(new JavaTimeModule())
            .disable(SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);

    public static <T> T readFromFile(String filePath, Class<T> clazz) throws IOException {
        return objectMapper.readValue(new File(filePath), clazz);
    }

    public static <T> T readFromFile(String filePath, TypeReference<T> typeReference) throws IOException {
        return objectMapper.readValue(new File(filePath), typeReference);
    }

    public static <T> T readFromString(String json, Class<T> clazz) throws IOException {
        return objectMapper.readValue(json, clazz);
    }

    public static <T> List<T> readListFromFile(String filePath, Class<T> clazz) throws IOException {
        return objectMapper.readValue(new File(filePath), 
                objectMapper.getTypeFactory().constructCollectionType(List.class, clazz));
    }

    public static Map<String, Object> readMapFromFile(String filePath) throws IOException {
        return objectMapper.readValue(new File(filePath), 
                new TypeReference<Map<String, Object>>() {});
    }

    public static void writeToFile(String filePath, Object object) throws IOException {
        objectMapper.writerWithDefaultPrettyPrinter().writeValue(new File(filePath), object);
    }

    public static String toJsonString(Object object) throws IOException {
        return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(object);
    }

    public static JsonNode readTree(String json) throws IOException {
        return objectMapper.readTree(json);
    }

    public static JsonNode readTreeFromFile(String filePath) throws IOException {
        return objectMapper.readTree(new File(filePath));
    }

    public static String getValueFromJson(String json, String jsonPath) throws IOException {
        JsonNode rootNode = objectMapper.readTree(json);
        String[] paths = jsonPath.split("\\.");
        JsonNode currentNode = rootNode;
        
        for (String path : paths) {
            currentNode = currentNode.get(path);
            if (currentNode == null) {
                return null;
            }
        }
        return currentNode.asText();
    }

    public static <T> T convertValue(Object fromValue, Class<T> toValueType) {
        return objectMapper.convertValue(fromValue, toValueType);
    }

    public static boolean isValidJson(String json) {
        try {
            objectMapper.readTree(json);
            return true;
        } catch (IOException e) {
            return false;
        }
    }
}
