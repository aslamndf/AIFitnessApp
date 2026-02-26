package com.fitness.activity_service.dto;


import com.fasterxml.jackson.annotation.JsonProperty;
import com.fitness.activity_service.model.ActivityMetrics;
import com.fitness.activity_service.model.ActivityType;
import lombok.Data;

@Data
public class ActivityRequest {
    private String userId;

    @JsonProperty("type")
    private ActivityType activityType;

    private Integer duration; // in minutes
    private Integer caloriesBurned;
    private String startTime; // ISO 8601 format
    private ActivityMetrics metrics;



}
