package com.example.gamification.service.impl;

import com.example.gamification.model.UserPoints;
import com.example.gamification.repository.UserPointsRepository;
import com.example.gamification.service.LeaderboardService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeaderboardServiceImpl implements LeaderboardService {
    private final UserPointsRepository userPointsRepository;

    public LeaderboardServiceImpl(UserPointsRepository userPointsRepository) {
        this.userPointsRepository = userPointsRepository;
    }

    @Override
    public List<LeaderboardEntry> getTopUsers(int limit) {
        List<UserPoints> topUsers = userPointsRepository.findTopUsersOrderByPointsDesc(Math.max(1, limit));
        
        return topUsers.stream()
            .map(userPoints -> new LeaderboardEntry(userPoints.getUserId(), userPoints.getPoints()))
            .toList();
    }

    @Override
    public Rank getUserRank(Long userId) {
        Optional<UserPoints> userPointsOpt = userPointsRepository.findByUserId(userId);
        
        if (userPointsOpt.isEmpty()) {
            return new Rank(userId, null, 0L);
        }
        
        UserPoints userPoints = userPointsOpt.get();
        Long rank = userPointsRepository.countUsersWithHigherPoints(userPoints.getPoints());
        
        return new Rank(userId, rank, userPoints.getPoints());
    }
}


