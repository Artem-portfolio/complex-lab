package com.example.user_service.controller;

import com.example.user_service.model.User;
import com.example.user_service.service.UserService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1") // Зробимо однаковий префікс для всіх контролерів
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    // GET /api/v1/users
    @GetMapping("/users")
    public List<User> getAll() {
        return userService.getAllUsers();
    }

    // GET /api/v1/users/{id}
    @GetMapping("/users/{id}")
    public User getById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    // POST /api/v1/users
    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public User create(@Valid @RequestBody User user) {
        return userService.createUser(user);
    }

    // ВИПРАВЛЕНО: Повне оновлення (Вимога №2 - PUT)
    @PutMapping("/users/{id}")
    public User update(@PathVariable Long id, @Valid @RequestBody User userDetails) {
        // Тепер ми реально оновлюємо дані в БД через сервіс
        return userService.updateUser(id, userDetails);
    }

    // ВИПРАВЛЕНО: Реальне видалення (Вимога №2 - DELETE)
    @DeleteMapping("/users/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT) // 204 код - стандарт для видалення
    public void delete(@PathVariable Long id) {
        // Тепер ми реально видаляємо запис з бази даних
        userService.deleteUser(id);
    }
}