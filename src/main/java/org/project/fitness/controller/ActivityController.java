package org.project.fitness.controller;

import org.project.fitness.dto.ActivityDTO;
import org.project.fitness.service.ActivityService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
public class ActivityController {

    private final ActivityService activityService;

    public ActivityController(ActivityService activityService) {
        this.activityService = activityService;
    }

    @PostMapping("/activities")
    public ResponseEntity<ActivityDTO> addActivity(@RequestBody ActivityDTO activityDTO) {
        return ResponseEntity.ok(activityService.addActivity(activityDTO));
    }

    @GetMapping("/activities")
    public ResponseEntity<List<ActivityDTO>> getUserActivities(@RequestHeader(value = "X-User-Id") String userId) {
        return ResponseEntity.ok(activityService.getUserActivities(userId));
    }
}
