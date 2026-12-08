package com.example.test_practice.controller;

import java.util.Map;
import java.util.UUID;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import lombok.extern.slf4j.Slf4j;

@RestController
@RequestMapping("/mock-exotel/v1")
@Slf4j
public class ExotelMockController {
    @PostMapping("/calls")
    public Map<String, String> placeCall(@RequestBody Map<String, String> request) {
        log.info("Mock exotel received call request");

        return Map.of(
                "callSid", "CA-" + UUID.randomUUID().toString().substring(0, 8),
                "status", "queued");
    }
}
