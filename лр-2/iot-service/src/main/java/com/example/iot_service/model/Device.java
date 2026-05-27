package com.example.iot_service.model;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import jakarta.validation.constraints.NotBlank;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Data
@Entity // Це робить клас таблицею в БД
@NoArgsConstructor
@AllArgsConstructor
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Автоінкремент ID
    private Long id;

    @NotBlank(message = "Назва обов'язкова")
    private String name;

    private String type;
    private String status;
    private Long userId;
}