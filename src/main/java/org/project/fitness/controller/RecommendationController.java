package org.project.fitness.controller;

import org.project.fitness.dto.RecommendationRequest;
import org.project.fitness.dto.RecommendationResponse;
import org.project.fitness.service.RecommendationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recommendation")
public class RecommendationController {

    private final RecommendationService recommendationService;

    public RecommendationController(RecommendationService recommendationService){
        this.recommendationService = recommendationService;
    }
    @PostMapping("/generate")
    public ResponseEntity<RecommendationResponse> generateRecommendation(@RequestBody RecommendationRequest request){
        RecommendationResponse response = recommendationService.generateRecommendation(request);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<RecommendationResponse>> getUserRecommendations(@PathVariable("userId") String userId){
        List<RecommendationResponse> recommendations = recommendationService.getRecommendationsByUser(userId);
        return ResponseEntity.ok(recommendations);
    }

    @GetMapping("activity/{activityId}")
    public ResponseEntity<List<RecommendationResponse>> getActivityRecommendation(@PathVariable("activityId") String activityId){
        List<RecommendationResponse> recommendations = recommendationService.getRecommendationsByActivity(activityId);
        return ResponseEntity.ok(recommendations);
    }
}
