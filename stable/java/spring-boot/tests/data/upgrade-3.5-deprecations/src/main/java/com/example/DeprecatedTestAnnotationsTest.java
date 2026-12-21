package com.example;

import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.boot.test.mock.mockito.SpyBean;
import org.springframework.boot.test.web.client.TestRestTemplate;

public class DeprecatedTestAnnotationsTest {

    @MockBean
    private ExampleService mockService;

    @SpyBean
    private ExampleService spyService;

    private TestRestTemplate restTemplate =
            new TestRestTemplate(TestRestTemplate.HttpClientOption.ENABLE_REDIRECTS);

    static class ExampleService {
        public String greet() {
            return "hi";
        }
    }
}
