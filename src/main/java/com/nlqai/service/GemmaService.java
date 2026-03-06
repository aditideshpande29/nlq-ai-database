package com.nlqai.service;

import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class GemmaService {

    private final String OLLAMA_URL = "http://localhost:11434/api/generate";

    public String generateSQL(String prompt) {

        RestTemplate restTemplate = new RestTemplate();

        Map<String, Object> body = new HashMap<>();
        body.put("model", "gemma:2b");
        body.put("prompt", prompt);
        body.put("stream", false);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> request =
                new HttpEntity<>(body, headers);

        try {

            Map response = restTemplate.postForObject(
                    OLLAMA_URL,
                    request,
                    Map.class
            );

            if (response != null && response.containsKey("response")) {
                return response.get("response").toString();
            }

        } catch (Exception e) {
            System.out.println("AI Error: " + e.getMessage());
        }

        return "";
    }
}