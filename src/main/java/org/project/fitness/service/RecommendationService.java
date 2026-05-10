package org.project.fitness.service;

import java.util.List;
import java.util.stream.Collectors;

import org.project.fitness.dto.RecommendationRequest;
import org.project.fitness.dto.RecommendationResponse;
import org.project.fitness.model.Activity;
import org.project.fitness.model.Recommendation;
import org.project.fitness.model.User;
import org.project.fitness.repository.ActivityRepository;
import org.project.fitness.repository.RecommendationRepository;
import org.project.fitness.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class RecommendationService {

    public final RecommendationRepository recommendationRepository;
    public final UserRepository userRepository;
    public final ActivityRepository activityRepository;

    public RecommendationService(RecommendationRepository recommendationRepository, UserRepository userRepository, ActivityRepository activityRepository) {
        this.recommendationRepository = recommendationRepository;
        this.userRepository = userRepository;
        this.activityRepository = activityRepository;
    }

    public RecommendationResponse generateRecommendation(RecommendationRequest request) {
        User user = userRepository.findById(request.getUserId())
                .orElseThrow(()->new RuntimeException("user not found"));
        Activity activity = activityRepository.findById(request.getActivityId())
                .orElseThrow(()->new RuntimeException("activity not found"));
        Recommendation recommendation = Recommendation.builder()
                .user(user)
                .activity(activity)
                .improvement(request.getImprovement())
                .safety(request.getSafety())
                .suggestion(request.getSuggestion())
                .build();

        Recommendation savedRecommendation = recommendationRepository.save(recommendation);
        return mapToRecommendationResponse(savedRecommendation);
    }

    public List<RecommendationResponse> getRecommendationsByUser(String userId) {
        List<Recommendation> recommendations = recommendationRepository.findByUserId(userId);
        return recommendations.stream()
                .map(this::mapToRecommendationResponse)
                .collect(Collectors.toList());
    }

    public List<RecommendationResponse> getRecommendationsByActivity(String activityId) {
        List<Recommendation> recommendations = recommendationRepository.findByActivityId(activityId);
        return recommendations.stream()
                .map(this::mapToRecommendationResponse)
                .collect(Collectors.toList());
    }

    private RecommendationResponse mapToRecommendationResponse(Recommendation recommendation) {
        RecommendationResponse recommendationResponse = new RecommendationResponse();
        recommendationResponse.setId(recommendation.getId());
        recommendationResponse.setUserId(recommendation.getUser().getId());
        recommendationResponse.setActivityId(recommendation.getActivity().getId());
        recommendationResponse.setType(recommendation.getType());
        recommendationResponse.setRecommendation(recommendation.getRecommendation());
        recommendationResponse.setImprovement(recommendation.getImprovement());
        recommendationResponse.setSafety(recommendation.getSafety());
        recommendationResponse.setSuggestion(recommendation.getSuggestion());
        return recommendationResponse;
    }

    public List<RecommendationResponse> getAllRecommendations() {
        List<Recommendation> recommendations = recommendationRepository.findAll();
        return recommendations.stream()
                .map(this::mapToRecommendationResponse)
                .collect(Collectors.toList());
    }
}
