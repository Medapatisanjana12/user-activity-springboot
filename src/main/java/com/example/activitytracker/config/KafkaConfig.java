package com.example.activitytracker.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.listener.DeadLetterPublishingRecoverer;
import org.springframework.kafka.listener.DefaultErrorHandler;
import org.springframework.util.backoff.FixedBackOff;

@Configuration
public class KafkaConfig {

    public static final String ACTIVITY_TOPIC = "user-activity-events";
    public static final String ACTIVITY_DLT_TOPIC = "user-activity-events.DLT";

    @Bean
    public NewTopic activityEventsTopic() {
        return TopicBuilder.name(ACTIVITY_TOPIC)
                .partitions(3)
                .replicas(1)
                .build();
    }

    @Bean
    public NewTopic activityEventsDltTopic() {
        return TopicBuilder.name(ACTIVITY_DLT_TOPIC)
                .partitions(1)
                .replicas(1)
                .build();
    }

    @Bean
    public DefaultErrorHandler errorHandler(org.springframework.kafka.core.KafkaOperations<Object, Object> template) {
        // Send to DLT with 0 retries on specific exception (or all exceptions in this case)
        DeadLetterPublishingRecoverer recoverer = new DeadLetterPublishingRecoverer(template,
                (r, e) -> new org.apache.kafka.common.TopicPartition(ACTIVITY_DLT_TOPIC, -1));
        
        return new DefaultErrorHandler(recoverer, new FixedBackOff(0L, 0L));
    }
}
