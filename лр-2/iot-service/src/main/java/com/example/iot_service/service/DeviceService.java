package com.example.iot_service.service;

import com.example.iot_service.client.UserClient;
import com.example.iot_service.model.Device;
import com.example.iot_service.repository.DeviceRepository;
import java.util.List;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class DeviceService {
    private final DeviceRepository deviceRepository;
    private final UserClient userClient;

    public DeviceService(DeviceRepository deviceRepository, UserClient userClient) {
        this.deviceRepository = deviceRepository;
        this.userClient = userClient;
    }

    @Transactional(readOnly = true)
    public Page<Device> getAllDevices(Pageable pageable) {
        return deviceRepository.findAll(pageable);
    }


    @Cacheable(value = "devices", key = "#id")
    @Transactional(readOnly = true)
    public Device getDeviceById(Long id) {

        try {
            Thread.sleep(3000); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        return deviceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Пристрій не знайдено, ID: " + id));
    }

    public Device createDevice(Device device) {
        checkUserExists(device.getUserId());
        return deviceRepository.save(device);
    }

    // ОЧИЩЕННЯ КЕШУ: при оновленні даних старий запис у Redis видаляється
    @CacheEvict(value = "devices", key = "#id")
    public Device updateDevice(Long id, Device deviceDetails) {
        Device device = getDeviceById(id);

        if (!device.getUserId().equals(deviceDetails.getUserId())) {
            checkUserExists(deviceDetails.getUserId());
        }

        device.setName(deviceDetails.getName());
        device.setType(deviceDetails.getType());
        device.setStatus(deviceDetails.getStatus());
        device.setUserId(deviceDetails.getUserId());

        return deviceRepository.save(device);
    }

    // ОЧИЩЕННЯ КЕШУ: при видаленні пристрою дані видаляються і з Redis
    @CacheEvict(value = "devices", key = "#id")
    public void deleteDevice(Long id) {
        Device device = getDeviceById(id);
        deviceRepository.delete(device);
    }

    public List<Device> getDevicesByUserId(Long userId) {
        return deviceRepository.findByUserId(userId);
    }

    private void checkUserExists(Long userId) {
        try {
            userClient.getUserById(userId);
        } catch (Exception e) {
            throw new RuntimeException("Міжсервісна помилка: Користувач не знайдений або сервіс недоступний.");
        }
    }
}