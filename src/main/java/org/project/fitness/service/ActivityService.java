package org.project.fitness.service;

import org.project.fitness.dto.ActivityDTO;
import org.project.fitness.model.Activity;
import org.project.fitness.model.ActivityType;
import org.project.fitness.model.User;
import org.project.fitness.repository.ActivityRepository;
import org.project.fitness.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActivityService {

    private final ActivityRepository activityRepository;
    private final UserRepository userRepository;

    public ActivityService(ActivityRepository activityRepository, UserRepository userRepository) {
        this.activityRepository = activityRepository;
        this.userRepository = userRepository;
    }

    public ActivityDTO addActivity(ActivityDTO activityDTO) {
        User user = userRepository.findById("f4025571-25a5-4038-ad06-53a122f7ddc5").orElseThrow(()->new RuntimeException("invalid user" + activityDTO.getUserId()));
        Activity newActivity = Activity.builder()
                .duration(activityDTO.getDuration())
                .caloriesBurned(activityDTO.getCaloriesBurned())
                .activityType(ActivityType.valueOf(activityDTO.getActivityType()))
                .startTime(activityDTO.getStartTime())
                .additionalMetrics(activityDTO.getAdditionalMetrics())
                .user(user)
                .build();

        Activity savedActivity = activityRepository.save(newActivity);
        return mapToActivityResponse(savedActivity);
    }

    public List<ActivityDTO> getUserActivities(String userId) {
        List<Activity> activities = activityRepository.findByUserId(userId);
        return activities.stream()
                .map(this::mapToActivityResponse)
                .collect(Collectors.toList());
    }

    private ActivityDTO mapToActivityResponse(Activity savedActivity) {
        ActivityDTO activityResponse = new ActivityDTO();
        activityResponse.setId(savedActivity.getId());
        activityResponse.setActivityType(savedActivity.getActivityType().name());
        activityResponse.setCaloriesBurned(savedActivity.getCaloriesBurned());
        activityResponse.setDuration(savedActivity.getDuration());
        activityResponse.setStartTime(savedActivity.getStartTime());
        activityResponse.setCreatedAt(savedActivity.getCreatedAt());
        activityResponse.setUpdatedAt(savedActivity.getUpdatedAt());
        activityResponse.setAdditionalMetrics(savedActivity.getAdditionalMetrics());
        activityResponse.setUserId(savedActivity.getUser().getId());
        return activityResponse;
    }

}
