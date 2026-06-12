package com.example.activitytracker.consumer;

import com.example.activitytracker.config.KafkaConfig;
import com.example.activitytracker.model.ActivityEvent;
import com.example.activitytracker.service.ActivityStore;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class ActivityConsumer {

    private final ActivityStore activityStore;

    @KafkaListener(topics = KafkaConfig.ACTIVITY_TOPIC, groupId = "activity-tracker-group")
    public void consume(ActivityEvent event) {
        log.info("Received event: {}", event);

        if (event.getUserId() == null) {
            log.error("Received event with null userId. Throwing exception to route to DLT.");
            throw new IllegalArgumentException("userId cannot be null");
        }

        activityStore.addActivity(event);
        log.info("Event processed successfully for user: {}", event.getUserId());
    }
}
