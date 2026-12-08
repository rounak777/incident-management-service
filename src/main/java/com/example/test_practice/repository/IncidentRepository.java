package com.example.test_practice.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.test_practice.entity.Incident;

public interface IncidentRepository extends JpaRepository<Incident, String>{
    Optional<Incident> findByServiceIdAndDedupKey(String serviceId, String dedupKey);
}
