package com.example.gamification.controller;

import com.example.gamification.service.AiScoringService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/gamification/ai")
public class AiController {
    private final AiScoringService aiScoringService;

    public AiController(AiScoringService aiScoringService) {
        this.aiScoringService = aiScoringService;
    }

    @GetMapping("/users/{userId}/engagement-score")
    public ResponseEntity<Double> predictEngagement(@PathVariable Long userId) {
        return ResponseEntity.ok(aiScoringService.predictEngagementScore(userId));
    }
}


