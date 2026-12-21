package com.example;

import org.springframework.boot.task.TaskExecutorBuilder;
import org.springframework.boot.task.TaskExecutorCustomizer;
import org.springframework.boot.task.TaskSchedulerBuilder;
import org.springframework.boot.task.TaskSchedulerCustomizer;
import org.springframework.boot.autoconfigure.transaction.PlatformTransactionManagerCustomizer;
import org.springframework.boot.web.server.SslStoreProvider;
import org.springframework.boot.autoconfigure.mongo.MongoPropertiesClientSettingsBuilderCustomizer;
import org.springframework.boot.autoconfigure.security.oauth2.client.OAuth2ClientPropertiesRegistrationAdapter;
import org.springframework.boot.context.config.DelegatingApplicationContextInitializer;
import org.springframework.boot.context.config.DelegatingApplicationListener;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.scheduling.concurrent.ThreadPoolTaskScheduler;

// Removed-in-3.4/3.5 task builder/customizer APIs (present in Boot 3.1)
public class RemovedApisConfig {

    private final TaskExecutorBuilder taskExecutorBuilder;
    private final TaskSchedulerBuilder taskSchedulerBuilder;

    public RemovedApisConfig(TaskExecutorBuilder taskExecutorBuilder,
                             TaskSchedulerBuilder taskSchedulerBuilder) {
        this.taskExecutorBuilder = taskExecutorBuilder;
        this.taskSchedulerBuilder = taskSchedulerBuilder;
    }

    public ThreadPoolTaskExecutor buildExecutor() {
        return taskExecutorBuilder.build();
    }

    public ThreadPoolTaskScheduler buildScheduler() {
        return taskSchedulerBuilder.build();
    }

    public TaskExecutorCustomizer executorCustomizer() {
        return executor -> executor.setCorePoolSize(4);
    }

    public TaskSchedulerCustomizer schedulerCustomizer() {
        return scheduler -> scheduler.setPoolSize(4);
    }

    public PlatformTransactionManagerCustomizer txCustomizer() {
        return transactionManager -> {
            // customize
        };
    }

    // removed in 3.1->3.3 (deprecated in 3.1)
    public SslStoreProvider sslStoreProvider() {
        return new SslStoreProvider() {
            @Override
            public java.security.KeyStore getKeyStore() {
                return null;
            }

            @Override
            public java.security.KeyStore getTrustStore() {
                return null;
            }
        };
    }

    public MongoPropertiesClientSettingsBuilderCustomizer mongoCustomizer() {
        return null;
    }

    public OAuth2ClientPropertiesRegistrationAdapter oauth2Adapter() {
        return null;
    }

    public DelegatingApplicationContextInitializer delegatingInitializer() {
        return new DelegatingApplicationContextInitializer();
    }

    public DelegatingApplicationListener delegatingListener() {
        return new DelegatingApplicationListener<>();
    }
}
