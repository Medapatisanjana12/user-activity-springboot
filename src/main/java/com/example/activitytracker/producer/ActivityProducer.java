package com.example.activitytracker.producer;

import com.example.activitytracker.config.KafkaConfig;
import com.example.activitytracker.model.ActivityEvent;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class ActivityProducer {

    private final KafkaTemplate<String, ActivityEvent> kafkaTemplate;

    public String sendActivity(ActivityEvent event) {
        String eventId = UUID.randomUUID().toString();
        log.info("Sending event with ID: {} for user: {}", eventId, event.getUserId());
        
        // Use userId as the partition key. If userId is null, it sends null key.
        kafkaTemplate.send(KafkaConfig.ACTIVITY_TOPIC, event.getUserId(), event);
        
        return eventId;
    }
}
