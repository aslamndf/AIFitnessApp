package com.fitness.activity_service.service;


import com.fitness.activity_service.dto.ActivityRequest;
import com.fitness.activity_service.dto.ActivityResponse;
import com.fitness.activity_service.model.Activity;
import com.fitness.activity_service.model.ActivityType;
import com.fitness.activity_service.repo.ActivityRepo;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ActivityService {

    @Autowired
    private ActivityRepo activityRepo;
    private final UserValidationService userValidationService;
    private final RabbitTemplate rabbitTemplate;

    @Value("${rabbitmq.exchange.name}")
    private String exchange;

    @Value("${rabbitmq.routing.key}")
    private String routingKey;

    public ActivityResponse trackActivity(ActivityRequest request) {
        ActivityType type = request.getActivityType() != null ? request.getActivityType() : ActivityType.OTHER;

        boolean isValidUser = userValidationService.validateUser(request.getUserId());
        if (!isValidUser) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid User ID: " + request.getUserId());
        }
        Activity activity = Activity.builder()
                .userId(request.getUserId())
                .type(type)
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .startTime(request.getStartTime() != null ? LocalDateTime.parse(request.getStartTime()) : null)
                .metrics(request.getMetrics())
                .build();

        Activity savedActivity = activityRepo.save(activity);

        //publish to RabbitMQ for AI processing
        try {
            // Assuming you have a RabbitMQ template configured
            rabbitTemplate.convertAndSend(exchange, routingKey, savedActivity);
            // rabbitTemplate.convertAndSend(exchange, routingKey, mapToResponse(savedActivity));
        } catch (Exception e) {
            log.error("Failed to publish activity to RabbitMQ: {}", e.getMessage());
        }

        return mapToResponse(savedActivity);
    }

    private ActivityResponse mapToResponse(Activity activity) {
        ActivityResponse response = new ActivityResponse();
        response.setId(activity.getId());
        response.setUserId(activity.getUserId());
        response.setType(activity.getType());
        response.setDuration(activity.getDuration());
        response.setCaloriesBurned(activity.getCaloriesBurned());
        response.setStartTime(activity.getStartTime());
        response.setMetrics(activity.getMetrics());
        response.setCreatedAt(activity.getCreatedAt());
        response.setUpdatedAt(activity.getUpdatedAt());
        return response;
    }

    public List<ActivityResponse> getActivities(String userId) {
        List<Activity> activities = activityRepo.findByUserId(userId);
        return activities.stream().map(this::mapToResponse).toList();
    }


    public ActivityResponse getActivityById(Long activityId) {

        return activityRepo.findById(activityId)
                .map(this::mapToResponse)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Activity not found with id: " + activityId
                ));
    }
}
