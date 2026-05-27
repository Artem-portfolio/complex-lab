package com.example.iot_service.service;

import com.example.iot_service.model.Telemetry;
import com.example.iot_service.repository.TelemetryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional 
public class TelemetryService {
    private final TelemetryRepository telemetryRepository;

    public TelemetryService(TelemetryRepository telemetryRepository) {
        this.telemetryRepository = telemetryRepository;
    }

    @Transactional(readOnly = true)
    public List<Telemetry> getAllTelemetry() {
        return telemetryRepository.findAll();
    }

    @Transactional(readOnly = true)
    public Telemetry getTelemetryById(Long id) {
        return telemetryRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Телеметрію не знайдено, ID: " + id));
    }

    public Telemetry createTelemetry(Telemetry telemetry) {
        return telemetryRepository.save(telemetry);
    }

    // НОВИЙ МЕТОД: Оновлення (PUT)
    public Telemetry updateTelemetry(Long id, Telemetry details) {
        Telemetry telemetry = getTelemetryById(id);
        
        telemetry.setValue(details.getValue());
        telemetry.setTimestamp(details.getTimestamp());
        telemetry.setDeviceId(details.getDeviceId());
        
        return telemetryRepository.save(telemetry);
    }

    // НОВИЙ МЕТОД: Видалення (DELETE)
    public void deleteTelemetry(Long id) {
        Telemetry telemetry = getTelemetryById(id);
        telemetryRepository.delete(telemetry);
    }

    // Додатковий метод для фільтрації (Вимога №4 методички)
    @Transactional(readOnly = true)
    public List<Telemetry> getTelemetryByDeviceId(Long deviceId) {
        return telemetryRepository.findByDeviceId(deviceId);
    }
}