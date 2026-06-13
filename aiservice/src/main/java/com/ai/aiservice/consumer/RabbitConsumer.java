package com.ai.aiservice.consumer;

import com.ai.aiservice.dto.Activity;
import com.ai.aiservice.service.RecommendationService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class RabbitConsumer {

    private final RecommendationService recommendationService;

    @RabbitListener(queues = "activity-queue")
    public void onActivityMessage(Activity message) {
        log.info("message consumed: {}", message);
        recommendationService.generateAndSave(message);
    }
}
