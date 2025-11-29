package ru.kpfu.itis.mukminov.fx.chat.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import ru.kpfu.itis.mukminov.fx.chat.http.MyHttpClient;
import ru.kpfu.itis.mukminov.fx.chat.model.CommandList;
import ru.kpfu.itis.mukminov.fx.chat.model.WeatherResponse;

import java.util.Map;

public class ChatService {
    private static final ObjectMapper objectMapper = new ObjectMapper();

    public static String makeCommand(String command) {
        try {
            switch (CommandList.fromString(command.split(" ")[0])) {
                case LIST -> {
                    return list();
                }
                case WEATHER -> {
                    return weather(command.split(" ")[1]);
                }
                case EXCHANGE -> {
                    return exchange(command.split(" ")[1]);
                }
            }
        } catch (IllegalArgumentException e) {
            return e.getMessage();
        }
        return "";
    }

    private static String list() {
        StringBuilder commands = new StringBuilder();
        for (CommandList command : CommandList.values()) {
            commands.append("/").append(command.name).append("\n");
        }
        return commands.toString();
    }

    private static String weather(String city) {
        MyHttpClient httpClient = new MyHttpClient();
        String API_KEY = "bd5e378503939ddaee76f12ad7a97608";
        String url = "https://api.openweathermap.org/data/2.5/weather?q=" + city + "&appid=" + API_KEY + "&units=metric&lang=ru";
        try {
            String answer = String.valueOf(objectMapper.readValue(httpClient.get(url, Map.of(), null), WeatherResponse.class));
            return answer;
        } catch (JsonProcessingException e) {
            throw new RuntimeException(e);
        }
    }

    private static String exchange(String currency) {
        try {
            String url = "https://open.er-api.com/v6/latest/" + currency.toUpperCase();
            String json = new MyHttpClient().get(url, Map.of(), null);

            Map<String, Object> map = objectMapper.readValue(json, Map.class);

            double rate = ((Map<String, Double>) map.get("rates")).get("RUB");

            return String.format("1 %s = %.2f RUB", currency.toUpperCase(), rate);
        } catch (Exception e) {
            return "Ошибка при получении валюты";
        }
    }
}