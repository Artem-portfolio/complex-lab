package com.example.iot_service.controller;

import com.example.iot_service.model.Device;
import com.example.iot_service.service.DeviceService;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1")
public class DeviceController {

    private final DeviceService deviceService;

    public DeviceController(DeviceService deviceService) {
        this.deviceService = deviceService;
    }

    // Оновлено для ПАГІНАЦІЇ (Вимога №4)
    // GET /api/v1/devices?page=0&size=5
   @GetMapping("/devices")
public Page<Device> getAll(
        @RequestParam(defaultValue = "0") int page,
        @RequestParam(defaultValue = "10") int size
) {
    // Створюємо об'єкт пагінації
    Pageable pageable = PageRequest.of(page, size);
    
    // Викликаємо оновлений метод сервісу
    return deviceService.getAllDevices(pageable);
}

    @GetMapping("/devices/{id}")
    public Device getById(@PathVariable Long id) {
        return deviceService.getDeviceById(id);
    }

    @PostMapping("/devices")
    @ResponseStatus(HttpStatus.CREATED)
    public Device create(@Valid @RequestBody Device device) {
        return deviceService.createDevice(device);
    }

    // НОВИЙ МЕТОД: Повне оновлення (Вимога №2 - PUT)
    @PutMapping("/devices/{id}")
    public Device update(@PathVariable Long id, @Valid @RequestBody Device deviceDetails) {
        return deviceService.updateDevice(id, deviceDetails);
    }

    @PostMapping("/users/{userId}/devices")
    @ResponseStatus(HttpStatus.CREATED)
    public Device createForUser(@PathVariable Long userId, @Valid @RequestBody Device device) {
        device.setUserId(userId); // Прив'язуємо пристрій до користувача
        return deviceService.createDevice(device);
    }

    // Отримання пристроїв конкретного користувача (ФІЛЬТРАЦІЯ - Вимога №4)
    @GetMapping("/users/{userId}/devices")
    public List<Device> getByUserId(@PathVariable Long userId) {
        return deviceService.getDevicesByUserId(userId);
    }

    @PatchMapping("/devices/{id}/status")
    public Device updateStatus(@PathVariable Long id, @RequestParam String status) {
        Device device = deviceService.getDeviceById(id);
        device.setStatus(status);
        return deviceService.createDevice(device); // Save оновлює існуючий запис
    }

    // Оновлено: Реальне видалення (Вимога №2 - DELETE)
    @DeleteMapping("/devices/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteDevice(@PathVariable Long id) {
        deviceService.deleteDevice(id);
    }
}