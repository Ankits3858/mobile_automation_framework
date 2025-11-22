package com.tmb.utils;

import org.apache.commons.io.FileUtils;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

public class FileUtilities {

    public static String readFile(String filePath) throws IOException {
        return FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);
    }

    public static List<String> readFileLines(String filePath) throws IOException {
        return FileUtils.readLines(new File(filePath), StandardCharsets.UTF_8);
    }

    public static void writeFile(String filePath, String content) throws IOException {
        FileUtils.writeStringToFile(new File(filePath), content, StandardCharsets.UTF_8);
    }

    public static void writeFileLines(String filePath, List<String> lines) throws IOException {
        FileUtils.writeLines(new File(filePath), lines, StandardCharsets.UTF_8);
    }

    public static void copyFile(String sourcePath, String destPath) throws IOException {
        FileUtils.copyFile(new File(sourcePath), new File(destPath));
    }

    public static void copyDirectory(String sourceDir, String destDir) throws IOException {
        FileUtils.copyDirectory(new File(sourceDir), new File(destDir));
    }

    public static void deleteFile(String filePath) throws IOException {
        FileUtils.delete(new File(filePath));
    }

    public static void deleteDirectory(String dirPath) throws IOException {
        FileUtils.deleteDirectory(new File(dirPath));
    }

    public static boolean fileExists(String filePath) {
        return Files.exists(Paths.get(filePath));
    }

    public static boolean directoryExists(String dirPath) {
        return Files.isDirectory(Paths.get(dirPath));
    }

    public static void createDirectory(String dirPath) throws IOException {
        Files.createDirectories(Paths.get(dirPath));
    }

    public static List<File> listFiles(String dirPath, String extension) {
        File directory = new File(dirPath);
        return FileUtils.listFiles(directory, new String[]{extension}, true)
                .stream()
                .collect(Collectors.toList());
    }

    public static List<File> listAllFiles(String dirPath) {
        File directory = new File(dirPath);
        return FileUtils.listFiles(directory, null, true)
                .stream()
                .collect(Collectors.toList());
    }

    public static long getFileSize(String filePath) {
        return FileUtils.sizeOf(new File(filePath));
    }

    public static String getFileExtension(String filePath) {
        return FileUtils.getExtension(filePath);
    }

    public static void moveFile(String sourcePath, String destPath) throws IOException {
        FileUtils.moveFile(new File(sourcePath), new File(destPath));
    }

    public static void zipDirectory(String sourceDir, String zipFilePath) throws IOException {
        Path sourcePath = Paths.get(sourceDir);
        
        try (ZipOutputStream zos = new ZipOutputStream(new FileOutputStream(zipFilePath))) {
            Files.walk(sourcePath)
                    .filter(path -> !Files.isDirectory(path))
                    .forEach(path -> {
                        ZipEntry zipEntry = new ZipEntry(sourcePath.relativize(path).toString());
                        try {
                            zos.putNextEntry(zipEntry);
                            Files.copy(path, zos);
                            zos.closeEntry();
                        } catch (IOException e) {
                            throw new RuntimeException("Error zipping file: " + path, e);
                        }
                    });
        }
    }

    public static void cleanDirectory(String dirPath) throws IOException {
        FileUtils.cleanDirectory(new File(dirPath));
    }

    public static String getTempDirectory() {
        return System.getProperty("java.io.tmpdir");
    }

    public static File createTempFile(String prefix, String suffix) throws IOException {
        return File.createTempFile(prefix, suffix);
    }
}
