package com.example.test_practice.client;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

@Component
public class NotificationClient {
    private final RestClient restClient;

    public NotificationClient(@Value("${exotel.url}") String baseUrl) {
        this.restClient = RestClient.builder()
                .baseUrl(baseUrl)
                .build();
    }

    public String placeCall(String phoneNumber, String message) {
        Map<String, String> request = Map.of(
                "to", phoneNumber,
                "message", message);

        Map<String, Object> response = restClient.post()
                .uri("/v1/calls")
                .body(request)
                .retrieve()
                .body(Map.class);

        if (response == null || response.get("callSid") == null) {
            throw new IllegalStateException("Invalid exotel response");
        }

        return response.get("callSid").toString();
    }
}
