package com.example.order_service.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
import tools.jackson.databind.JsonNode;

@RestController
public class StudentClientController {

    private final RestClient restClient;

    public StudentClientController() {
        this.restClient = RestClient.builder()
                .baseUrl("http://student-app:8084")
                .build();
    }

    @GetMapping("/orders/student-data")
    public String getStudents() {
        return restClient.get()
                .uri("/students")
                .retrieve()
                .body(String.class);
    }
}