package com.tmb.utils;

import com.evanlennick.retry4j.CallExecutorBuilder;
import com.evanlennick.retry4j.Status;
import com.evanlennick.retry4j.config.RetryConfig;
import com.evanlennick.retry4j.config.RetryConfigBuilder;

import java.time.Duration;
import java.util.concurrent.Callable;

public class RetryUtils {

    public static <T> T executeWithRetry(Callable<T> callable, int maxAttempts, long delayMs) {
        RetryConfig config = new RetryConfigBuilder()
                .retryOnAnyException()
                .withMaxNumberOfTries(maxAttempts)
                .withDelayBetweenTries(Duration.ofMillis(delayMs))
                .withExponentialBackoff()
                .build();

        Status<T> status = new CallExecutorBuilder<T>()
                .config(config)
                .build()
                .execute(callable);

        return status.getResult();
    }

    public static <T> T executeWithRetry(Callable<T> callable, int maxAttempts) {
        return executeWithRetry(callable, maxAttempts, 1000);
    }

    public static void executeWithRetry(Runnable runnable, int maxAttempts, long delayMs) {
        Callable<Void> callable = () -> {
            runnable.run();
            return null;
        };
        executeWithRetry(callable, maxAttempts, delayMs);
    }

    public static boolean retryUntilTrue(Callable<Boolean> condition, int maxAttempts, long intervalMs) {
        for (int i = 0; i < maxAttempts; i++) {
            try {
                if (condition.call()) {
                    return true;
                }
                Thread.sleep(intervalMs);
            } catch (Exception e) {
                // Continue retrying
            }
        }
        return false;
    }

    public static <T> T executeWithCustomRetry(Callable<T> callable, 
                                                int maxAttempts, 
                                                long initialDelayMs,
                                                Class<? extends Exception>... retryOnExceptions) {
        int attempt = 0;
        long delay = initialDelayMs;
        
        while (attempt < maxAttempts) {
            try {
                return callable.call();
            } catch (Exception e) {
                attempt++;
                boolean shouldRetry = false;
                
                for (Class<? extends Exception> exceptionClass : retryOnExceptions) {
                    if (exceptionClass.isInstance(e)) {
                        shouldRetry = true;
                        break;
                    }
                }
                
                if (!shouldRetry || attempt >= maxAttempts) {
                    throw new RuntimeException("Failed after " + attempt + " attempts", e);
                }
                
                try {
                    Thread.sleep(delay);
                    delay *= 2; // Exponential backoff
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Retry interrupted", ie);
                }
            }
        }
        throw new RuntimeException("Failed after " + maxAttempts + " attempts");
    }
}
