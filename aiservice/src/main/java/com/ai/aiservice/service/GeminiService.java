package com.ai.aiservice.service;

import com.ai.aiservice.config.GeminiConfig;
import com.ai.aiservice.dto.GeminiResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class GeminiService {

    private final GeminiConfig geminiConfig;
    private final WebClient webClient;
    private final ObjectMapper objectMapper;

    public GeminiResponse generateRecommendation(String prompt) {
        Map<String, Object> requestBody = Map.of(
                "contents", List.of(
                        Map.of("parts", List.of(
                                Map.of("text", prompt)
                        ))
                )
        );

        String rawResponse = webClient
                .post()
                .uri(geminiConfig.getUrl() + "?key=" + geminiConfig.getKey())
                .bodyValue(requestBody)
                .retrieve()
                .bodyToMono(String.class)
                .block();

        return parseResponse(rawResponse);
    }

    private GeminiResponse parseResponse(String rawResponse) {
        try {
            JsonNode root = objectMapper.readTree(rawResponse);

            // Extract text from Gemini response structure
            String text = root
                    .path("candidates")
                    .get(0)
                    .path("content")
                    .path("parts")
                    .get(0)
                    .path("text")
                    .asText();

            // Clean markdown if Gemini wraps response in ```json ... ```
            text = text.replaceAll("```json", "").replaceAll("```", "").trim();

            return objectMapper.readValue(text, GeminiResponse.class);

        } catch (Exception e) {
            log.error("Failed to parse Gemini response", e);
            // Return default response on failure
            GeminiResponse fallback = new GeminiResponse();
            fallback.setWorkoutRecommendation("Unable to generate recommendation");
            fallback.setDietarySuggestion("Unable to generate suggestion");
            fallback.setRecoveryTip("Unable to generate tip");
            fallback.setOverallInsight("Unable to generate insight");
            return fallback;
        }
    }
}