package com.fitness.activity_service.model;

import jakarta.persistence.Embeddable;
import lombok.Data;

@Data
@Embeddable
public class ActivityMetrics {

    private Double distance;     // in km
    private Integer steps;
    private Integer avgHeartRate;
}
