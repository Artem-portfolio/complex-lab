package com.example.user_service.service;

import com.example.user_service.model.User;
import com.example.user_service.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional 
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true) // Оптимізація для читання
    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    @Transactional(readOnly = true)
    public User getUserById(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Користувача не знайдено, ID: " + id));
    }

    public User createUser(User user) {
        return userRepository.save(user);
    }

    // НОВИЙ МЕТОД: Оновлення користувача (PUT)
    public User updateUser(Long id, User userDetails) {
        User user = getUserById(id); // Знаходимо існуючого або кидаємо помилку
        
        user.setUsername(userDetails.getUsername());
        user.setEmail(userDetails.getEmail());
        
        return userRepository.save(user);
    }

    // НОВИЙ МЕТОД: Видалення користувача (DELETE)
    public void deleteUser(Long id) {
        User user = getUserById(id); // Знаходимо існуючого
        userRepository.delete(user);
    }
}