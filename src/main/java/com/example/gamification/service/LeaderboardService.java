package com.example.gamification.service;

import java.util.List;

public interface LeaderboardService {
    List<LeaderboardEntry> getTopUsers(int limit);
    Rank getUserRank(Long userId);

    class LeaderboardEntry {
        public Long userId;
        public long points;
        public LeaderboardEntry(Long userId, long points) {
            this.userId = userId;
            this.points = points;
        }
    }

    class Rank {
        public Long userId;
        public Long rank; // 1-based, null if not ranked
        public long points;
        public Rank(Long userId, Long rank, long points) {
            this.userId = userId;
            this.rank = rank;
            this.points = points;
        }
    }
}


