package com.example.gamification.service.impl;

import com.example.gamification.service.AiScoringService;
import org.springframework.stereotype.Service;

@Service
public class AiScoringServiceStub implements AiScoringService {
    @Override
    public double predictEngagementScore(Long userId) {
        // Placeholder: later call out to Python service via REST
        return (userId % 100) / 100.0;
    }
}


