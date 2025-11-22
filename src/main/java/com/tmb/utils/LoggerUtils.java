package com.tmb.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoggerUtils {

    private static final Logger logger = LoggerFactory.getLogger(LoggerUtils.class);

    public static void info(String message) {
        logger.info(message);
    }

    public static void debug(String message) {
        logger.debug(message);
    }

    public static void warn(String message) {
        logger.warn(message);
    }

    public static void error(String message) {
        logger.error(message);
    }

    public static void error(String message, Throwable throwable) {
        logger.error(message, throwable);
    }

    public static void trace(String message) {
        logger.trace(message);
    }

    public static Logger getLogger(Class<?> clazz) {
        return LoggerFactory.getLogger(clazz);
    }

    public static void logTestStart(String testName) {
        logger.info("═══════════════════════════════════════════════════════");
        logger.info("Starting Test: {}", testName);
        logger.info("═══════════════════════════════════════════════════════");
    }

    public static void logTestEnd(String testName, String status) {
        logger.info("═══════════════════════════════════════════════════════");
        logger.info("Test: {} - Status: {}", testName, status);
        logger.info("═══════════════════════════════════════════════════════");
    }

    public static void logStep(String stepDescription) {
        logger.info("STEP: {}", stepDescription);
    }

    public static void logAssertion(String assertion) {
        logger.info("ASSERTION: {}", assertion);
    }

    public static void logException(String context, Exception e) {
        logger.error("Exception in {}: {}", context, e.getMessage(), e);
    }
}
