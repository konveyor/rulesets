package com.example;

import io.micrometer.core.instrument.binder.jersey.server.JerseyTagsProvider;

// Jersey metrics: Micrometer deprecated its Jersey support in favor of jersey-micrometer (Boot 3.3)
public class CustomJerseyTagsProvider implements JerseyTagsProvider {

    @Override
    public io.micrometer.core.instrument.Tags httpRequestTags(
            org.glassfish.jersey.server.ContainerRequest request,
            org.glassfish.jersey.server.ContainerResponse response) {
        return io.micrometer.core.instrument.Tags.empty();
    }

    @Override
    public io.micrometer.core.instrument.Tags httpLongRequestTags(
            org.glassfish.jersey.server.ContainerRequest request, Long duration) {
        return io.micrometer.core.instrument.Tags.empty();
    }
}
