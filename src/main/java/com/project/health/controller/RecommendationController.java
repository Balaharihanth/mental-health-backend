package com.project.health.controller;

import com.project.health.model.Recommendation;
import com.project.health.model.Attempt;
import com.project.health.service.RecommendationService;
import com.project.health.service.AttemptService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/recommendations")
public class RecommendationController {

    private final RecommendationService recommendationService;
    private final AttemptService attemptService;

    public RecommendationController(RecommendationService recommendationService,
                                    AttemptService attemptService) {
        this.recommendationService = recommendationService;
        this.attemptService = attemptService;
    }

    @PostMapping("/attempt/{attemptId}")
    public ResponseEntity<Recommendation> generateRecommendation(@PathVariable Long attemptId) {
        Attempt attempt = attemptService.getAttemptById(attemptId);
        Recommendation recommendation = recommendationService.generateRecommendation(attempt);
        return ResponseEntity.status(HttpStatus.CREATED).body(recommendation);
    }

    @GetMapping
    public ResponseEntity<List<Recommendation>> getAllRecommendations() {
        return ResponseEntity.ok(recommendationService.getAllRecommendations());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Recommendation> getRecommendationById(@PathVariable Long id) {
        return ResponseEntity.ok(recommendationService.getRecommendationById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteRecommendation(@PathVariable Long id) {
        Boolean deleted = recommendationService.deleteRecommendation(id);
        if(deleted) {
        	 return ResponseEntity.noContent().build();
        }
       return ResponseEntity.notFound().build();
    }
}
