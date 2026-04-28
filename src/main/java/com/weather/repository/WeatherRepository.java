package com.weather.repository;

import com.weather.model.Weather;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface WeatherRepository extends JpaRepository<Weather, Long> {
    // JpaRepository уже содержит все CRUD методы:
    // save(), findAll(), findById(), deleteById(), count(), etc.

    // Дополнительный метод для поиска по городу
    List<Weather> findByCityOrderByQueryTimeDesc(String city);
}