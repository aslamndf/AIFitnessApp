package com.fitness.activity_service.repo;

import com.fitness.activity_service.model.Activity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ActivityRepo extends JpaRepository<Activity, Long> {

    List<Activity> findByUserId(String userId);
}
