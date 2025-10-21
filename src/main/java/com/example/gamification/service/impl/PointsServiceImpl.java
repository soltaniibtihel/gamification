package com.example.gamification.service.impl;

import com.example.gamification.model.UserPoints;
import com.example.gamification.repository.UserPointsRepository;
import com.example.gamification.repository.UserRepository;
import com.example.gamification.service.PointsService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PointsServiceImpl implements PointsService {
    private final UserRepository userRepository;
    private final UserPointsRepository userPointsRepository;

    public PointsServiceImpl(UserRepository userRepository,
                             UserPointsRepository userPointsRepository) {
        this.userRepository = userRepository;
        this.userPointsRepository = userPointsRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public long getPoints(Long userId) {
        return userPointsRepository.findByUserId(userId)
                .map(UserPoints::getPoints)
                .orElse(0L);
    }

    @Override
    @Transactional
    public long addPoints(Long userId, long delta, String reason) {
        userRepository.findById(userId).orElseThrow(() -> new IllegalArgumentException("User not found: " + userId));

        UserPoints userPoints = userPointsRepository.findByUserId(userId).orElseGet(() -> {
            UserPoints up = new UserPoints();
            up.setUserId(userId);
            up.setPoints(0L);
            return up;
        });

        long newPoints = Math.max(0L, userPoints.getPoints() + delta);
        userPoints.setPoints(newPoints);
        userPointsRepository.save(userPoints);

        return newPoints;
    }
}


