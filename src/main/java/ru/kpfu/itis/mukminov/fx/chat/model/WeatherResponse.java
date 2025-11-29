package ru.kpfu.itis.mukminov.fx.chat.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class WeatherResponse {
    public String name;

    @JsonProperty("main")
    public MainData main;

    @JsonProperty("weather")
    public WeatherItem[] weather; // Массив!

    @Override
    public String toString() {
        return String.format("%s\nТемпература: %.1f°C\nВлажность: %d%%\nГород: %s",
                getDescription(),
                main != null ? main.temp : 0,
                main != null ? main.humidity : 0,
                name != null ? name : "Неизвестно");
    }

    public String getDescription() {
        return weather != null && weather.length > 0 ?
                weather[0].description : "N/A";
    }
}

@JsonIgnoreProperties(ignoreUnknown = true)
class MainData {
    public double temp;
    public int humidity;
}

@JsonIgnoreProperties(ignoreUnknown = true)
class WeatherItem {
    public String description;
}
