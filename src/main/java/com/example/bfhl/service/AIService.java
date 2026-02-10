package com.example.bfhl.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Map;

@Service
public class AIService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private static final String URL =
            "https://generativelanguage.googleapis.com/v1/models/gemini-2.5-flash:generateContent?key=";

    public String getAIAnswer(String question) {

        RestTemplate restTemplate = new RestTemplate();

        Map<String, Object> body = Map.of(
                "contents", List.of(
                        Map.of(
                                "parts", List.of(
                                        Map.of("text", "Answer in ONE WORD only: " + question)
                                )
                        )
                )
        );

        try {
            Map response = restTemplate.postForObject(
                    URL + apiKey,
                    body,
                    Map.class
            );

            Map candidate = (Map) ((List) response.get("candidates")).get(0);
            Map content = (Map) candidate.get("content");
            Map part = (Map) ((List) content.get("parts")).get(0);

            String text = (String) part.get("text");
            return text.trim().split("\\s+")[0];

        } catch (Exception e) {
            throw new RuntimeException("AI API Failed");
        }
    }
}
