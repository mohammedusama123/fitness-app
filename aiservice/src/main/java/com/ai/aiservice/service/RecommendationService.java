package com.ai.aiservice.service;

import com.ai.aiservice.dto.Activity;
import com.ai.aiservice.dto.GeminiResponse;
import com.ai.aiservice.entity.Recommendation;
import com.ai.aiservice.repository.RecommendationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class RecommendationService {

    private final GeminiService geminiService;
    private final RecommendationRepository recommendationRepository;

    public List<Recommendation> getUserRecommendations(String userId) {
        List<Recommendation> recommendations = recommendationRepository.findByUserId(userId);
        if (recommendations.isEmpty()) {
            throw new RuntimeException("Recommendation not found");
        }
        return recommendations;
    }

    public Recommendation getRecommendationById(String id) {
        return recommendationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Recommendation not found"));
    }

    // Called by RabbitMQ consumer after receiving activity
    public Recommendation generateAndSave(Activity activity) {
        String prompt = buildPrompt(activity);
        GeminiResponse aiResponse = geminiService.generateRecommendation(prompt);
        log.info("ai response " + aiResponse);

        Recommendation recommendation = Recommendation.builder()
                .userId(activity.getUserId())
                .activityType(activity.getActivityType())
                .recommendedWorkout(aiResponse.getWorkoutRecommendation())
                .dietarySuggestion(aiResponse.getDietarySuggestion())
                .recoveryTip(aiResponse.getRecoveryTip())
                .overallInsight(aiResponse.getOverallInsight())
                .build();

        return recommendationRepository.save(recommendation);
    }

    private String buildPrompt(Activity activity) {
        return String.format("""
            Analyze this fitness activity and provide recommendations in the following JSON format only, no extra text:
            {
                "workoutRecommendation": "...",
                "dietarySuggestion": "...",
                "recoveryTip": "...",
                "overallInsight": "..."
            }
            
            Activity Type: %s
            Activity Duration: %s minutes
            """,
                activity.getActivityType(),
                activity.getDuration()
        );
    }


}