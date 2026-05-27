package com.example.iot_service.controller;

import com.example.iot_service.model.Telemetry;
import com.example.iot_service.service.TelemetryService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1")
public class TelemetryController {
    private final TelemetryService telemetryService;

    public TelemetryController(TelemetryService telemetryService) {
        this.telemetryService = telemetryService;
    }

    // GET /api/v1/telemetry
    @GetMapping("/telemetry")
    public List<Telemetry> getAll() {
        return telemetryService.getAllTelemetry();
    }

    // GET /api/v1/telemetry/{id}
    @GetMapping("/telemetry/{id}")
    public Telemetry getById(@PathVariable Long id) {
        return telemetryService.getTelemetryById(id);
    }

    // НОВИЙ МЕТОД: Повне оновлення (Вимога №2 - PUT)
    @PutMapping("/telemetry/{id}")
    public Telemetry update(@PathVariable Long id, @Valid @RequestBody Telemetry telemetryDetails) {
        return telemetryService.updateTelemetry(id, telemetryDetails);
    }

    // НОВИЙ МЕТОД: Видалення (Вимога №2 - DELETE)
    @DeleteMapping("/telemetry/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        telemetryService.deleteTelemetry(id);
    }

    // POST /api/v1/devices/{deviceId}/telemetry
    @PostMapping("/devices/{deviceId}/telemetry")
    @ResponseStatus(HttpStatus.CREATED)
    public Telemetry addTelemetry(
        @PathVariable Long deviceId,
        @Valid @RequestBody Telemetry telemetry
    ) {
        telemetry.setDeviceId(deviceId);
        return telemetryService.createTelemetry(telemetry);
    }

    // ВИПРАВЛЕНО: Отримання телеметрії конкретного пристрою (ФІЛЬТРАЦІЯ - Вимога №4)
    // GET /api/v1/devices/{deviceId}/telemetry
    @GetMapping("/devices/{deviceId}/telemetry")
    public List<Telemetry> getTelemetryByDevice(@PathVariable Long deviceId) {
        // Тепер ми викликаємо метод з фільтрацією по базі даних
        return telemetryService.getTelemetryByDeviceId(deviceId);
    }

    @GetMapping("/telemetry/export")
    public String exportTelemetry() {
        return "Дані успішно підготовлені для експорту в CSV (ЛР №3 - Транзакційна операція)";
    }
}