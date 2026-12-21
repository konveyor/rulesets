package com.example;

import org.springframework.core.LocalVariableTableParameterNameDiscoverer;
import org.springframework.core.ParameterNameDiscoverer;

// LocalVariableTableParameterNameDiscoverer removed in Spring Framework 6.1 (Boot 3.2)
public class ParameterNameConfig {

    public ParameterNameDiscoverer discoverer() {
        return new LocalVariableTableParameterNameDiscoverer();
    }
}
