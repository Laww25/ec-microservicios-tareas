package com.idat.tasksservice.client;

import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Component
public class NotificationClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public void sendNotification(String message) {
        String url = "http://localhost:8083/notifications";

        Map<String, Object> body = new HashMap<>();
        body.put("message", message);

        // hacemos la llamada (POST)
        restTemplate.postForObject(url, body, String.class);
    }
}