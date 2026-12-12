package com.devsecops.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class HelloController {

    @GetMapping("/api/info")
    public Map<String, String> home() {
        return Map.of(
            "application", "Secure DevSecOps Demo",
            "status", "Running",
            "version", "1.0.0"
        );
    }

    @GetMapping("/api/hello")
    public Map<String, String> hello() {
        return Map.of(
            "message", "Welcome to the DevSecOps Pipeline!"
        );
    }
}
