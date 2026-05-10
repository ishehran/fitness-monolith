package org.project.fitness.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.project.fitness.model.Activity;
import org.project.fitness.model.User;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RecommendationResponse {
    private String id;
    private String userId;
    private String activityId;
    private String type;
    private String recommendation;
    private List<String> improvement;
    private List<String> suggestion;
    private List<String> safety;

}
