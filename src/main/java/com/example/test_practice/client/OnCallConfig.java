package com.example.test_practice.client;

import java.util.Map;

import org.springframework.stereotype.Component;

@Component
public class OnCallConfig {

    private final Map<String, String> onCallNumbers = Map.of(
            "svc-payments", "+919900112233",
            "svc-checkout", "+919900445566",
            "svc-search", "+919900778899");

    public String getOnCallNumber(String serviceId) {
        return onCallNumbers.get(serviceId);
    }
}
