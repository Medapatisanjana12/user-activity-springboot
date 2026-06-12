package com.example.activitytracker.service;

import com.example.activitytracker.model.ActivityEvent;
import com.example.activitytracker.model.ActivityStats;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class ActivityStore {

    private final Map<String, List<ActivityEvent>> userActivities = new ConcurrentHashMap<>();
    private final AtomicLong totalEvents = new AtomicLong(0);
    private final Map<String, AtomicLong> eventsByAction = new ConcurrentHashMap<>();

    public void addActivity(ActivityEvent event) {
        if (event.getUserId() == null) {
            return; // Safety guard, should be caught by consumer
        }
        
        userActivities.computeIfAbsent(event.getUserId(), k -> new CopyOnWriteArrayList<>())
                      .add(event);

        totalEvents.incrementAndGet();

        if (event.getAction() != null) {
            eventsByAction.computeIfAbsent(event.getAction(), k -> new AtomicLong(0))
                          .incrementAndGet();
        }
    }

    public List<ActivityEvent> getActivitiesForUser(String userId) {
        return userActivities.getOrDefault(userId, Collections.emptyList());
    }

    public ActivityStats getStats() {
        Map<String, Long> actionStats = eventsByAction.entrySet().stream()
                .collect(Collectors.toMap(Map.Entry::getKey, e -> e.getValue().get()));
        
        return ActivityStats.builder()
                .totalEvents(totalEvents.get())
                .eventsByAction(actionStats)
                .build();
    }
}
