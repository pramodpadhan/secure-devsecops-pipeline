package com.devsecops.demo;

import org.junit.jupiter.api.Test;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloControllerTest {

    private final HelloController controller = new HelloController();

    @Test
    void testHomeEndpoint() {
        Map<String, String> response = controller.home();

        assertEquals("Secure DevSecOps Demo",
                response.get("application"));
        assertEquals("Running", response.get("status"));
        assertEquals("1.0.0", response.get("version"));
    }

    @Test
    void testHelloEndpoint() {
        Map<String, String> response = controller.hello();

        assertEquals("Welcome to the DevSecOps Pipeline!",
                response.get("message"));
    }
}
