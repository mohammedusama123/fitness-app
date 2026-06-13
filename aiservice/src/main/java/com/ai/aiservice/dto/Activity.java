package com.ai.aiservice.dto;

import lombok.Data;

@Data
public class Activity {

    private String id;

    private String userId;
    private String activityType;        // RUNNING, CYCLING etc
    private String duration;
}
