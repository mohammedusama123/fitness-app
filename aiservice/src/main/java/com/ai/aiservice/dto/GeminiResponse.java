package com.ai.aiservice.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class GeminiResponse {
    // AI generated fields
    private String workoutRecommendation;
    private String dietarySuggestion;   // "Increase protein intake"
    private String recoveryTip;
    private String overallInsight;
}
