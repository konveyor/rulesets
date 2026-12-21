package com.example;

import java.util.concurrent.Executor;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.web.client.RestTemplateBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.task.TaskExecutor;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.client.RestTemplate;

@Configuration
public class ExecutorConfig {

    // requests the auto-configured executor by the old bean name (renamed in 3.5)
    @Bean
    public Runnable usesTaskExecutor(@Qualifier("taskExecutor") Executor executor) {
        return executor::toString;
    }

    // old name used with @Async
    @Async("taskExecutor")
    public void asyncMethod() {
    }

    // HTTP client auto-detection changed in 3.4
    @Bean
    public RestTemplate restTemplate(RestTemplateBuilder builder) {
        return builder.build();
    }

    // keep a TaskExecutor reference so the file resolves
    @Bean
    public TaskExecutor taskExecutorRef() {
        return new org.springframework.core.task.SimpleAsyncTaskExecutor();
    }
}
