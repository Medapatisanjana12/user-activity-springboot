package com.example.activitytracker.controller;

import com.example.activitytracker.model.ActivityEvent;
import com.example.activitytracker.model.ActivityResponse;
import com.example.activitytracker.model.ActivityStats;
import com.example.activitytracker.producer.ActivityProducer;
import com.example.activitytracker.service.ActivityStore;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activity")
@RequiredArgsConstructor
public class ActivityController {

    private final ActivityProducer activityProducer;
    private final ActivityStore activityStore;

    @PostMapping
    public ResponseEntity<ActivityResponse> ingestActivity(@RequestBody ActivityEvent event) {
        String eventId = activityProducer.sendActivity(event);
        ActivityResponse response = ActivityResponse.builder()
                .status("ACCEPTED")
                .eventId(eventId)
                .build();
        return ResponseEntity.status(HttpStatus.ACCEPTED).body(response);
    }

    @GetMapping("/{userId}")
    public ResponseEntity<List<ActivityEvent>> getUserActivities(@PathVariable String userId) {
        List<ActivityEvent> activities = activityStore.getActivitiesForUser(userId);
        return ResponseEntity.ok(activities);
    }

    @GetMapping("/stats")
    public ResponseEntity<ActivityStats> getStats() {
        ActivityStats stats = activityStore.getStats();
        return ResponseEntity.ok(stats);
    }
}
