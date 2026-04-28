package com.weather.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDateTime;

public class WeatherDTO {

    @NotBlank(message = "❌ City name is required")
    @Size(min = 2, max = 100, message = "❌ City name must be between 2 and 100 characters")
    @Pattern(regexp = "[a-zA-Zа-яА-Я\\s-]+", message = "❌ City name can only contain letters, spaces and hyphens")
    private String city;

    @NotNull(message = "❌ Temperature is required")
    @DecimalMin(value = "-90.0", message = "❌ Temperature cannot be below -90°C")
    @DecimalMax(value = "60.0", message = "❌ Temperature cannot be above 60°C")
    private Double temperature;

    // Getters and Setters
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }

    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
}