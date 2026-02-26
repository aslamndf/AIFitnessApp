package com.fitness.aiservice.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "recommendations")
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Recommendation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    @Column(name = "activity_id", nullable = false)
    private String activityId;

    @Column(name = "user_id", nullable = false)
    private String userId;

    @Column(name = "activity_type")
    private String activityType;

    @Column(columnDefinition = "TEXT")
    private String recommendation;

    @ElementCollection
    @CollectionTable(name = "recommendation_improvements",
            joinColumns = @JoinColumn(name = "recommendation_id"))
    @Column(name = "improvement")
    private List<String> improvements;

    @ElementCollection
    @CollectionTable(name = "recommendation_suggestions",
            joinColumns = @JoinColumn(name = "recommendation_id"))
    @Column(name = "suggestion")
    private List<String> suggestions;

    @ElementCollection
    @CollectionTable(name = "recommendation_safety",
            joinColumns = @JoinColumn(name = "recommendation_id"))
    @Column(name = "safety_note")
    private List<String> safety;

    @CreationTimestamp
    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt;
}