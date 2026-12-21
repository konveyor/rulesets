package com.example;

import org.springframework.boot.actuate.endpoint.web.annotation.ServletEndpoint;
import org.springframework.boot.actuate.endpoint.web.annotation.ControllerEndpoint;
import org.springframework.boot.actuate.endpoint.web.annotation.RestControllerEndpoint;
import org.springframework.http.client.OkHttp3ClientHttpRequestFactory;

public class DeprecatedEndpointConfig {

    @ServletEndpoint(id = "servlet-endpoint")
    public static class MyServletEndpoint {
    }

    @ControllerEndpoint(id = "controller-endpoint")
    public static class MyControllerEndpoint {
    }

    @RestControllerEndpoint(id = "rest-endpoint")
    public static class MyRestControllerEndpoint {
    }

    public OkHttp3ClientHttpRequestFactory okhttpFactory() {
        return new OkHttp3ClientHttpRequestFactory();
    }
}
