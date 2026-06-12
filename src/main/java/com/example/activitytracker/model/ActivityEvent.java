package com.example.activitytracker.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ActivityEvent {
    private String userId;
    private String action; // PAGE_VIEW, CLICK, PURCHASE, LOGOUT
    private String resourceId;
    private Long timestamp;
}
