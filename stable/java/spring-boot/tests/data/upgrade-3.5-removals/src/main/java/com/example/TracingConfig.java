package com.example;

import org.springframework.boot.actuate.autoconfigure.tracing.zipkin.ZipkinRestTemplateBuilderCustomizer;

// Zipkin customizer removed in 3.5 (deprecated in 3.3)
public class TracingConfig {

    public ZipkinRestTemplateBuilderCustomizer zipkinCustomizer() {
        return builder -> {
            // customize
        };
    }
}
