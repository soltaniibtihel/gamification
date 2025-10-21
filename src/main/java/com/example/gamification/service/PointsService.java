package com.example.gamification.service;

public interface PointsService {
    long getPoints(Long userId);
    long addPoints(Long userId, long delta, String reason);
}


