package com.weather.controller;

import com.weather.dto.WeatherDTO;
import com.weather.model.Weather;
import com.weather.repository.WeatherRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@Controller
public class WeatherController {

    @Autowired
    private WeatherRepository weatherRepository;

    // READ - показать все записи
    @GetMapping("/")
    public String showHomePage(Model model) {
        model.addAttribute("weatherDTO", new WeatherDTO());
        model.addAttribute("history", weatherRepository.findAll());
        return "index";
    }

    // CREATE - добавить новую запись о погоде
    @PostMapping("/save")
    public String saveWeather(@Valid @ModelAttribute("weatherDTO") WeatherDTO dto,
                              BindingResult bindingResult,
                              Model model) {

        // Если есть ошибки валидации — вернуть форму с ошибками
        if (bindingResult.hasErrors()) {
            model.addAttribute("history", weatherRepository.findAll());
            return "index";
        }

        // Описание погоды на основе температуры
        String description = generateDescription(dto.getTemperature());

        // Создаём сущность
        Weather weather = new Weather(
                dto.getCity().trim(),
                dto.getTemperature(),
                description,
                LocalDateTime.now()
        );

        // Сохраняем в БД
        weatherRepository.save(weather);

        return "redirect:/";
    }

    // UPDATE - редактировать описание погоды
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable Long id, Model model) {
        Weather weather = weatherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Weather not found with id: " + id));
        model.addAttribute("weather", weather);
        return "edit";
    }

    @PostMapping("/update/{id}")
    public String updateWeather(@PathVariable Long id,
                                @RequestParam String description,
                                Model model) {
        Weather weather = weatherRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Weather not found with id: " + id));

        // Валидация описания
        if (description == null || description.trim().isEmpty()) {
            model.addAttribute("error", "Description cannot be empty");
            model.addAttribute("weather", weather);
            return "edit";
        }

        weather.setDescription(description.trim());
        weatherRepository.save(weather);

        return "redirect:/";
    }

    // DELETE - удалить запись
    @GetMapping("/delete/{id}")
    public String deleteWeather(@PathVariable Long id) {
        weatherRepository.deleteById(id);
        return "redirect:/";
    }

    // Вспомогательный метод для генерации описания погоды
    private String generateDescription(double temperature) {
        if (temperature < -20) {
            return "❄️ Extreme cold! Stay indoors!";
        } else if (temperature < -10) {
            return "❄️ Freezing cold, wear warm clothes";
        } else if (temperature < 0) {
            return "☃️ Below zero, be careful on ice";
        } else if (temperature < 10) {
            return "☁️ Cold, take a jacket";
        } else if (temperature < 20) {
            return "🌤️ Pleasant weather";
        } else if (temperature < 30) {
            return "☀️ Warm, enjoy the sun";
        } else {
            return "🔥 Very hot! Stay hydrated!";
        }
    }
}