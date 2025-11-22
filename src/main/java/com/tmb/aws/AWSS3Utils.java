package com.tmb.aws;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3ClientBuilder;
import com.amazonaws.services.s3.model.*;
import com.tmb.utils.LoggerUtils;
import com.tmb.utils.PropertyUtils;

import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;

public class AWSS3Utils {

    private final AmazonS3 s3Client;
    private final String bucketName;

    public AWSS3Utils() {
        String accessKey = PropertyUtils.getPropertyValue("aws.accesskey");
        String secretKey = PropertyUtils.getPropertyValue("aws.secretkey");
        String region = PropertyUtils.getPropertyValue("aws.region");
        this.bucketName = PropertyUtils.getPropertyValue("aws.s3.bucket");

        BasicAWSCredentials awsCredentials = new BasicAWSCredentials(accessKey, secretKey);
        this.s3Client = AmazonS3ClientBuilder.standard()
                .withCredentials(new AWSStaticCredentialsProvider(awsCredentials))
                .withRegion(Regions.fromName(region))
                .build();
        
        LoggerUtils.info("AWS S3 Client initialized for bucket: " + bucketName);
    }

    public AWSS3Utils(String bucketName) {
        this();
        this.bucketName = bucketName;
    }

    public void uploadFile(String filePath, String s3Key) {
        try {
            File file = new File(filePath);
            PutObjectRequest request = new PutObjectRequest(bucketName, s3Key, file);
            request.setCannedAcl(CannedAccessControlList.PublicRead);
            
            s3Client.putObject(request);
            LoggerUtils.info("File uploaded successfully to S3: " + s3Key);
            LoggerUtils.info("S3 URL: " + getFileUrl(s3Key));
        } catch (Exception e) {
            LoggerUtils.error("Error uploading file to S3", e);
            throw new RuntimeException("Failed to upload file to S3", e);
        }
    }

    public void uploadDirectory(String directoryPath, String s3Prefix) {
        File directory = new File(directoryPath);
        if (!directory.isDirectory()) {
            throw new IllegalArgumentException("Path is not a directory: " + directoryPath);
        }

        uploadDirectoryRecursive(directory, directory.getAbsolutePath(), s3Prefix);
    }

    private void uploadDirectoryRecursive(File directory, String basePath, String s3Prefix) {
        for (File file : directory.listFiles()) {
            if (file.isDirectory()) {
                uploadDirectoryRecursive(file, basePath, s3Prefix);
            } else {
                String relativePath = file.getAbsolutePath().substring(basePath.length() + 1);
                String s3Key = s3Prefix + "/" + relativePath.replace("\\", "/");
                uploadFile(file.getAbsolutePath(), s3Key);
            }
        }
    }

    public void uploadReports(String reportsDirectory) {
        String timestamp = String.valueOf(System.currentTimeMillis());
        String s3Prefix = "test-reports/" + timestamp;
        uploadDirectory(reportsDirectory, s3Prefix);
        LoggerUtils.info("Reports uploaded to S3 with prefix: " + s3Prefix);
    }

    public void downloadFile(String s3Key, String destinationPath) {
        try {
            S3Object s3Object = s3Client.getObject(bucketName, s3Key);
            S3ObjectInputStream inputStream = s3Object.getObjectContent();
            
            File file = new File(destinationPath);
            file.getParentFile().mkdirs();
            
            java.nio.file.Files.copy(inputStream, file.toPath(), 
                java.nio.file.StandardCopyOption.REPLACE_EXISTING);
            
            inputStream.close();
            LoggerUtils.info("File downloaded successfully from S3: " + s3Key);
        } catch (Exception e) {
            LoggerUtils.error("Error downloading file from S3", e);
            throw new RuntimeException("Failed to download file from S3", e);
        }
    }

    public boolean fileExists(String s3Key) {
        return s3Client.doesObjectExist(bucketName, s3Key);
    }

    public void deleteFile(String s3Key) {
        s3Client.deleteObject(bucketName, s3Key);
        LoggerUtils.info("File deleted from S3: " + s3Key);
    }

    public void deleteFiles(List<String> s3Keys) {
        DeleteObjectsRequest request = new DeleteObjectsRequest(bucketName);
        List<DeleteObjectsRequest.KeyVersion> keys = new ArrayList<>();
        
        for (String key : s3Keys) {
            keys.add(new DeleteObjectsRequest.KeyVersion(key));
        }
        
        request.setKeys(keys);
        s3Client.deleteObjects(request);
        LoggerUtils.info("Deleted " + s3Keys.size() + " files from S3");
    }

    public List<String> listFiles(String prefix) {
        List<String> fileKeys = new ArrayList<>();
        
        ObjectListing objectListing = s3Client.listObjects(bucketName, prefix);
        for (S3ObjectSummary summary : objectListing.getObjectSummaries()) {
            fileKeys.add(summary.getKey());
        }
        
        while (objectListing.isTruncated()) {
            objectListing = s3Client.listNextBatchOfObjects(objectListing);
            for (S3ObjectSummary summary : objectListing.getObjectSummaries()) {
                fileKeys.add(summary.getKey());
            }
        }
        
        return fileKeys;
    }

    public String getFileUrl(String s3Key) {
        return s3Client.getUrl(bucketName, s3Key).toString();
    }

    public String generatePresignedUrl(String s3Key, int expirationMinutes) {
        java.util.Date expiration = new java.util.Date();
        long expTimeMillis = expiration.getTime() + (expirationMinutes * 60 * 1000);
        expiration.setTime(expTimeMillis);
        
        return s3Client.generatePresignedUrl(bucketName, s3Key, expiration).toString();
    }

    public void copyFile(String sourceKey, String destinationKey) {
        CopyObjectRequest copyRequest = new CopyObjectRequest(bucketName, sourceKey, bucketName, destinationKey);
        s3Client.copyObject(copyRequest);
        LoggerUtils.info("File copied in S3 from " + sourceKey + " to " + destinationKey);
    }

    public long getFileSize(String s3Key) {
        ObjectMetadata metadata = s3Client.getObjectMetadata(bucketName, s3Key);
        return metadata.getContentLength();
    }

    public void close() {
        if (s3Client != null) {
            s3Client.shutdown();
        }
    }
}
