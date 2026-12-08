package com.example.test_practice.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.example.test_practice.entity.Incident;
import com.example.test_practice.service.IncidentService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
public class IncidentController {
    private final IncidentService IncidentService;

    @PostMapping("/alerts")
    @ResponseStatus(HttpStatus.CREATED)
    public Incident createAlert(@Valid @RequestBody Incident incident) {
        return IncidentService.createIncident(incident);
    }
}
