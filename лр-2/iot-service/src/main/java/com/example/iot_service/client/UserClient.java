package com.example.iot_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// Вказуємо назву та URL сервісу, до якого звертаємось
@FeignClient(
  name = "user-service",
  url = "http://user-service:8081/api/v1/users"
)
public interface UserClient {
  @GetMapping("/{id}")
  Object getUserById(@PathVariable("id") Long id);
}
