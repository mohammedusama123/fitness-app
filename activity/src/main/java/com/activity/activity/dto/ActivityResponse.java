package com.activity.activity.dto;

import com.activity.activity.entity.ActivityType;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@Builder
public class ActivityResponse {

    private String id;
    private String userId;
    private ActivityType activityType;
    private Integer duration;
    private Integer caloriesBurned;
    private Map<String, String> additionalMetrics;
    private LocalDateTime startTime;
    private LocalDateTime endTime;
}