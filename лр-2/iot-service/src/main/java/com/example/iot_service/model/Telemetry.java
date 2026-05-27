package com.example.iot_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity // Позначає клас як сутність для БД
@Table(name = "telemetries") // Вказує назву таблиці в БД
public class Telemetry {

    @Id // Позначає поле як первинний ключ (Primary Key)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Автоматична генерація ID (автоінкремент)
    private Long id;

    @NotNull(message = "ID пристрою є обов'язковим")
    private Long deviceId; 

    @NotNull(message = "Показник є обов'язковим (напр. температура)")
    private Double value;

    private String timestamp; 
}