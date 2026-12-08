package com.example.test_practice.service;

import java.util.UUID;

import javax.management.Notification;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import com.example.test_practice.client.NotificationClient;
import com.example.test_practice.client.OnCallConfig;
import com.example.test_practice.entity.Incident;
import com.example.test_practice.enums.AlertSeverity;
import com.example.test_practice.enums.IncidentStatus;
import com.example.test_practice.enums.NotificationStatus;
import com.example.test_practice.repository.IncidentRepository;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;


@Service
@RequiredArgsConstructor
@Slf4j
public class IncidentService {

    private final IncidentRepository incidentRepository;
    private final NotificationClient NotificationClient;
    private final OnCallConfig onCallConfig;

    public Incident createIncident(Incident incident) {
        var existing = incidentRepository.findByServiceIdAndDedupKey(incident.getServiceId(), incident.getDedupKey());

        if(existing.isPresent()) {
            log.info("Duplicate alert received for service id{}", incident.getServiceId());
            return existing.get();
        }

        incident.setIncidentId(UUID.randomUUID().toString());
        incident.setStatus(IncidentStatus.TRIGGERED);

        try {
            incident = incidentRepository.save(incident);
        } catch (DataIntegrityViolationException e) {
            return incidentRepository.findByServiceIdAndDedupKey(incident.getServiceId(), incident.getDedupKey()).orElseThrow(() -> e);
        }

        log.info("Incident created incidentId={}, serviceId={}, severity={}", incident.getIncidentId(), incident.getServiceId(), incident.getSeverity());

        if(incident.getSeverity() == AlertSeverity.CRITICAL) {
            handleCriticalEvent(incident);
        } else {
            incident.setNotificationStatus(NotificationStatus.SKIPPED);
            log.info("Notification skipped for incident={}", incident.getIncidentId());
        }

        return incidentRepository.save(incident);
    }

    private void handleCriticalEvent(Incident incident) {
        String phoneNumber = onCallConfig.getOnCallNumber(incident.getServiceId());

        if(phoneNumber == null) {
            incident.setNotificationStatus(NotificationStatus.FAILED);
            log.warn("No on-call number configured for incident id = {}", incident.getIncidentId());
            return;
        }

        String message = "CRITCAL: " + incident.getTitle() + " on  " + incident.getServiceId();

        try {
            String callSid = NotificationClient.placeCall(phoneNumber, message);

            incident.setStatus(IncidentStatus.NOTIFIED);
            incident.setNotificationStatus(NotificationStatus.SENT);
            log.info("Notification sent: incidentId={}, callSid={}", incident.getIncidentId(), callSid);

        } catch (HttpClientErrorException e) {
            incident.setNotificationStatus(NotificationStatus.FAILED);
            log.warn("Exotel rejected request: incidentId={}, status={}", incident.getIncidentId(), e.getStatusCode());
        }
    }

}
