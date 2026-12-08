package com.example.test_practice.entity;

import com.example.test_practice.enums.AlertSeverity;
import com.example.test_practice.enums.IncidentStatus;
import com.example.test_practice.enums.NotificationStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.Setter;

@Entity
@Table(name = "incidents", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"service_id", "dedup_key"})
})
@Getter
@Setter
@NoArgsConstructor
public class Incident {
    @Id
    @Column(name = "incident_id")
    private String incidentId;

    @NotBlank
    @Column(name = "service_id", nullable = false)
    private String serviceId;

    @NonNull
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private AlertSeverity severity;

    @NotBlank
    @Column(nullable = false)
    private String title;

    @NotBlank
    @Column(name = "dedup_key", nullable = false)
    private String dedupKey;

    @Enumerated(EnumType.STRING)
    private IncidentStatus status;

    @Enumerated(EnumType.STRING)
    private NotificationStatus notificationStatus;
}
