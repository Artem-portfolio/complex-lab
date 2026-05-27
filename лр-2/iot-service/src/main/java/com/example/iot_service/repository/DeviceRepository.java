package com.example.iot_service.repository;

import com.example.iot_service.model.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
// Змінюємо class на interface і наслідуємо JpaRepository
public interface DeviceRepository extends JpaRepository<Device, Long> {

    List<Device> findByUserId(Long userId);

    // Також можна додати пошук за статусом
    List<Device> findByStatus(String status);
}