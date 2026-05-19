package com.learnsquare.helloapi;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.web.client.TestRestTemplate;
import org.springframework.boot.test.web.server.LocalServerPort;

import static org.junit.jupiter.api.Assertions.assertEquals;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class HelloControllerTest {

    @LocalServerPort
    private int port;

    @Autowired
    private TestRestTemplate restTemplate;

    @Test
    void testHelloEndpoint() {
        String response = restTemplate.getForObject("http://localhost:" + port + "/hello", String.class);
        assertEquals("Hello Spring Boot!", response);
    }

    @Test
    void testHelloWithNameEndpoint() {
        String response = restTemplate.getForObject("http://localhost:" + port + "/hello/Rahul", String.class);
        assertEquals("Hello, Rahul!", response);
    }

    @Test
    void testApiStatusEndpoint() {
        String response = restTemplate.getForObject("http://localhost:" + port + "/api/status", String.class);
        assertEquals("API is running successfully", response);
    }
}
