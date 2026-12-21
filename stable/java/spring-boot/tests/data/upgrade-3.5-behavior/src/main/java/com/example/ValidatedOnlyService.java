package com.example;

import org.springframework.validation.annotation.Validated;

// Negative fixture: @Validated WITHOUT @ConfigurationProperties must NOT trigger the
// bean-validation rule (the rule requires both annotations on the same class).
@Validated
public class ValidatedOnlyService {

    @org.springframework.lang.NonNull
    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
