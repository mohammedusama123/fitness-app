package com.activity.activity.dto;

import com.activity.activity.entity.ActivityType;
import lombok.Data;
import java.util.Map;

@Data
public class ActivityRequest {

    private String userId;

    private ActivityType activityType;

    private Integer duration;
    private Integer caloriesBurned;
    private Map<String, String> additionalMetrics;
}