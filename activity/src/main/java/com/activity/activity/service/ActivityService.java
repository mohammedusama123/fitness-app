package com.activity.activity.service;

import com.activity.activity.config.RabbitConfig;
import com.activity.activity.dto.ActivityRequest;
import com.activity.activity.dto.ActivityResponse;
import com.activity.activity.entity.Activity;
import com.activity.activity.repository.ActivityRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ActivityService {

    private final UserValidationService userValidationService;
    private final ActivityRepository activityRepository;
    private final RabbitTemplate rabbitTemplate;

    public ActivityResponse trackActivity(ActivityRequest request) {

        Activity activity = Activity.builder()
                .userId(request.getUserId())
                .activityType(request.getActivityType())
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .additionalMetrics(request.getAdditionalMetrics())
                .build();

        ActivityResponse savedActivity = toResponse(activityRepository.save(activity));

        log.info("sending message to queue");
        rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE, RabbitConfig.ROUTING_KEY, savedActivity);//queue will be bind to this exchange using key
        return savedActivity;
    }

    public List<ActivityResponse> findByUserId(String userId) {
        return activityRepository.findByUserId(userId)
                .stream()
                .map(this::toResponse)
                .toList();
    }

    public ActivityResponse findById(String id) {
        return activityRepository.findById(id)
                .map(this::toResponse)
                .orElseThrow(() -> new RuntimeException("activity with " + id + " not found"));
    }

    private ActivityResponse toResponse(Activity activity) {
        return ActivityResponse.builder()
                .id(activity.getId())
                .userId(activity.getUserId())
                .activityType(activity.getActivityType())
                .duration(activity.getDuration())
                .caloriesBurned(activity.getCaloriesBurned())
                .additionalMetrics(activity.getAdditionalMetrics())
                .startTime(activity.getStartTime())
                .endTime(activity.getEndTime())
                .build();
    }
}
