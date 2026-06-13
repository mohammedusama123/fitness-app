package com.ai.aiservice.entity;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "recommendations")
@Data
@Builder
public class Recommendation {

        @Id
        private String id;

        private String userId;
        private String activityType;        // RUNNING, CYCLING etc

        // AI generated fields
        private String recommendedWorkout;  // "30 min moderate run"
        private String dietarySuggestion;   // "Increase protein intake"
        private String recoveryTip;
        private String overallInsight;

        @CreatedDate
        private LocalDateTime createdAt;

}
