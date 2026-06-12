package com.example.activitytracker.model;

import java.util.Map;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityStats {
    private long totalEvents;
    private Map<String, Long> eventsByAction;
}
