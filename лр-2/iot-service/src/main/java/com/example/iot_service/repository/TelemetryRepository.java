package com.example.iot_service.repository;

import com.example.iot_service.model.Telemetry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
// Змінюємо class на interface та наслідуємо JpaRepository
public interface TelemetryRepository extends JpaRepository<Telemetry, Long> {
    
    List<Telemetry> findByDeviceId(Long deviceId);
}