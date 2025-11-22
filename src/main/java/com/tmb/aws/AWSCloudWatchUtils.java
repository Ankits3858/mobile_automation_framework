package com.tmb.aws;

import com.amazonaws.auth.AWSStaticCredentialsProvider;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.regions.Regions;
import com.amazonaws.services.cloudwatch.AmazonCloudWatch;
import com.amazonaws.services.cloudwatch.AmazonCloudWatchClientBuilder;
import com.amazonaws.services.cloudwatch.model.*;
import com.tmb.utils.LoggerUtils;
import com.tmb.utils.PropertyUtils;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class AWSCloudWatchUtils {

    private final AmazonCloudWatch cloudWatchClient;
    private final String namespace;

    public AWSCloudWatchUtils(String namespace) {
        String accessKey = PropertyUtils.getPropertyValue("aws.accesskey");
        String secretKey = PropertyUtils.getPropertyValue("aws.secretkey");
        String region = PropertyUtils.getPropertyValue("aws.region");

        BasicAWSCredentials awsCredentials = new BasicAWSCredentials(accessKey, secretKey);
        this.cloudWatchClient = AmazonCloudWatchClientBuilder.standard()
                .withCredentials(new AWSStaticCredentialsProvider(awsCredentials))
                .withRegion(Regions.fromName(region))
                .build();
        
        this.namespace = namespace;
        LoggerUtils.info("AWS CloudWatch Client initialized for namespace: " + namespace);
    }

    public void publishMetric(String metricName, double value, StandardUnit unit) {
        try {
            MetricDatum datum = new MetricDatum()
                    .withMetricName(metricName)
                    .withValue(value)
                    .withUnit(unit)
                    .withTimestamp(new Date());

            PutMetricDataRequest request = new PutMetricDataRequest()
                    .withNamespace(namespace)
                    .withMetricData(datum);

            cloudWatchClient.putMetricData(request);
            LoggerUtils.info("Published metric: " + metricName + " = " + value);
        } catch (Exception e) {
            LoggerUtils.error("Error publishing metric to CloudWatch", e);
        }
    }

    public void publishMetricWithDimensions(String metricName, double value, 
                                           StandardUnit unit, List<Dimension> dimensions) {
        try {
            MetricDatum datum = new MetricDatum()
                    .withMetricName(metricName)
                    .withValue(value)
                    .withUnit(unit)
                    .withDimensions(dimensions)
                    .withTimestamp(new Date());

            PutMetricDataRequest request = new PutMetricDataRequest()
                    .withNamespace(namespace)
                    .withMetricData(datum);

            cloudWatchClient.putMetricData(request);
            LoggerUtils.info("Published metric with dimensions: " + metricName);
        } catch (Exception e) {
            LoggerUtils.error("Error publishing metric with dimensions", e);
        }
    }

    public void publishTestExecutionMetrics(String testName, long executionTimeMs, 
                                          String status, String environment) {
        List<Dimension> dimensions = new ArrayList<>();
        dimensions.add(new Dimension().withName("TestName").withValue(testName));
        dimensions.add(new Dimension().withName("Status").withValue(status));
        dimensions.add(new Dimension().withName("Environment").withValue(environment));

        publishMetricWithDimensions("TestExecutionTime", executionTimeMs, 
            StandardUnit.Milliseconds, dimensions);
        
        double statusValue = status.equalsIgnoreCase("PASSED") ? 1.0 : 0.0;
        publishMetricWithDimensions("TestSuccess", statusValue, StandardUnit.Count, dimensions);
    }

    public void publishTestSuiteMetrics(int totalTests, int passedTests, int failedTests, 
                                       long totalExecutionTimeMs) {
        publishMetric("TotalTests", totalTests, StandardUnit.Count);
        publishMetric("PassedTests", passedTests, StandardUnit.Count);
        publishMetric("FailedTests", failedTests, StandardUnit.Count);
        publishMetric("TestSuiteExecutionTime", totalExecutionTimeMs, StandardUnit.Milliseconds);
        
        double passRate = (totalTests > 0) ? ((double) passedTests / totalTests * 100) : 0;
        publishMetric("TestPassRate", passRate, StandardUnit.Percent);
    }

    public void publishAPIMetrics(String apiName, long responseTimeMs, int statusCode) {
        List<Dimension> dimensions = new ArrayList<>();
        dimensions.add(new Dimension().withName("API").withValue(apiName));
        dimensions.add(new Dimension().withName("StatusCode").withValue(String.valueOf(statusCode)));

        publishMetricWithDimensions("APIResponseTime", responseTimeMs, 
            StandardUnit.Milliseconds, dimensions);
        
        double successValue = (statusCode >= 200 && statusCode < 300) ? 1.0 : 0.0;
        publishMetricWithDimensions("APISuccess", successValue, StandardUnit.Count, dimensions);
    }

    public void logEvent(String message, String logGroup, String logStream) {
        LoggerUtils.info("CloudWatch Event: " + message);
        // Additional CloudWatch Logs implementation can be added here
    }

    public void close() {
        if (cloudWatchClient != null) {
            cloudWatchClient.shutdown();
        }
    }
}
