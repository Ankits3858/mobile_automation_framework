package com.tmb.aws;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.devicefarm.AWSDeviceFarm;
import com.amazonaws.services.devicefarm.AWSDeviceFarmClientBuilder;
import com.amazonaws.services.devicefarm.model.*;
import com.tmb.utils.LoggerUtils;
import com.tmb.utils.PropertyUtils;

import java.util.ArrayList;
import java.util.List;

public class AWSDeviceFarmUtils {

    private final AWSDeviceFarm deviceFarmClient;
    private String projectArn;

    public AWSDeviceFarmUtils() {
        String accessKey = PropertyUtils.getPropertyValue("aws.accesskey");
        String secretKey = PropertyUtils.getPropertyValue("aws.secretkey");
        
        BasicAWSCredentials awsCredentials = new BasicAWSCredentials(accessKey, secretKey);
        this.deviceFarmClient = AWSDeviceFarmClientBuilder.standard()
                .withCredentials(new AWSStaticCredentialsProvider(awsCredentials))
                .withRegion(Regions.US_WEST_2) // Device Farm is only in us-west-2
                .build();
        
        LoggerUtils.info("AWS Device Farm Client initialized");
    }

    public String createProject(String projectName) {
        try {
            CreateProjectRequest request = new CreateProjectRequest()
                    .withName(projectName);
            
            CreateProjectResult result = deviceFarmClient.createProject(request);
            this.projectArn = result.getProject().getArn();
            
            LoggerUtils.info("Created Device Farm project: " + projectName);
            LoggerUtils.info("Project ARN: " + projectArn);
            
            return projectArn;
        } catch (Exception e) {
            LoggerUtils.error("Error creating Device Farm project", e);
            throw new RuntimeException("Failed to create Device Farm project", e);
        }
    }

    public List<Project> listProjects() {
        try {
            ListProjectsRequest request = new ListProjectsRequest();
            ListProjectsResult result = deviceFarmClient.listProjects(request);
            
            LoggerUtils.info("Found " + result.getProjects().size() + " Device Farm projects");
            return result.getProjects();
        } catch (Exception e) {
            LoggerUtils.error("Error listing Device Farm projects", e);
            return new ArrayList<>();
        }
    }

    public String uploadApp(String appFilePath, String projectArn) {
        try {
            // Create upload
            CreateUploadRequest uploadRequest = new CreateUploadRequest()
                    .withName(appFilePath.substring(appFilePath.lastIndexOf("/") + 1))
                    .withType(UploadType.ANDROID_APP)
                    .withProjectArn(projectArn);
            
            CreateUploadResult uploadResult = deviceFarmClient.createUpload(uploadRequest);
            String uploadArn = uploadResult.getUpload().getArn();
            
            LoggerUtils.info("App upload initiated with ARN: " + uploadArn);
            return uploadArn;
        } catch (Exception e) {
            LoggerUtils.error("Error uploading app to Device Farm", e);
            throw new RuntimeException("Failed to upload app", e);
        }
    }

    public String scheduleRun(String projectArn, String appArn, String testPackageArn) {
        try {
            // Configure test
            ScheduleRunTest test = new ScheduleRunTest()
                    .withType(TestType.APPIUM_JAVA_TESTNG)
                    .withTestPackageArn(testPackageArn);
            
            // Configure device pool - use top devices
            String devicePoolArn = getTopDevicesPoolArn(projectArn);
            
            // Schedule run configuration
            ScheduleRunConfiguration configuration = new ScheduleRunConfiguration()
                    .withBillingMethod(BillingMethod.METERED);
            
            // Schedule run
            ScheduleRunRequest request = new ScheduleRunRequest()
                    .withProjectArn(projectArn)
                    .withAppArn(appArn)
                    .withDevicePoolArn(devicePoolArn)
                    .withTest(test)
                    .withConfiguration(configuration)
                    .withName("Automated Test Run - " + System.currentTimeMillis());
            
            ScheduleRunResult result = deviceFarmClient.scheduleRun(request);
            String runArn = result.getRun().getArn();
            
            LoggerUtils.info("Test run scheduled with ARN: " + runArn);
            return runArn;
        } catch (Exception e) {
            LoggerUtils.error("Error scheduling Device Farm run", e);
            throw new RuntimeException("Failed to schedule run", e);
        }
    }

    public Run getRunStatus(String runArn) {
        try {
            GetRunRequest request = new GetRunRequest().withArn(runArn);
            GetRunResult result = deviceFarmClient.getRun(request);
            return result.getRun();
        } catch (Exception e) {
            LoggerUtils.error("Error getting run status", e);
            return null;
        }
    }

    public void waitForRunCompletion(String runArn, int timeoutMinutes) {
        long startTime = System.currentTimeMillis();
        long timeout = timeoutMinutes * 60 * 1000;
        
        while (System.currentTimeMillis() - startTime < timeout) {
            Run run = getRunStatus(runArn);
            ExecutionStatus status = ExecutionStatus.fromValue(run.getStatus());
            
            LoggerUtils.info("Run status: " + status);
            
            if (status == ExecutionStatus.COMPLETED) {
                LoggerUtils.info("Run completed successfully");
                return;
            } else if (status == ExecutionStatus.ERRORED) {
                throw new RuntimeException("Run errored: " + run.getMessage());
            }
            
            try {
                Thread.sleep(30000); // Check every 30 seconds
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                throw new RuntimeException("Wait interrupted", e);
            }
        }
        
        throw new RuntimeException("Run did not complete within timeout");
    }

    private String getTopDevicesPoolArn(String projectArn) {
        try {
            ListDevicePoolsRequest request = new ListDevicePoolsRequest()
                    .withArn(projectArn)
                    .withType(DevicePoolType.CURATED);
            
            ListDevicePoolsResult result = deviceFarmClient.listDevicePools(request);
            
            // Find "Top Devices" pool
            for (DevicePool pool : result.getDevicePools()) {
                if (pool.getName().equals("Top Devices")) {
                    return pool.getArn();
                }
            }
            
            // Return first available pool if Top Devices not found
            if (!result.getDevicePools().isEmpty()) {
                return result.getDevicePools().get(0).getArn();
            }
            
            throw new RuntimeException("No device pools found");
        } catch (Exception e) {
            LoggerUtils.error("Error getting device pool", e);
            throw new RuntimeException("Failed to get device pool", e);
        }
    }

    public void close() {
        if (deviceFarmClient != null) {
            deviceFarmClient.shutdown();
        }
    }
}
