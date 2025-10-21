package com.example.gamification.repository;

import com.example.gamification.model.UserPoints;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserPointsRepository extends JpaRepository<UserPoints, Long> {
    Optional<UserPoints> findByUserId(Long userId);
    
    @Query(value = "SELECT * FROM user_points ORDER BY points DESC LIMIT :limit", nativeQuery = true)
    List<UserPoints> findTopUsersOrderByPointsDesc(@Param("limit") int limit);
    
    @Query(value = "SELECT COUNT(*) + 1 FROM user_points WHERE points > :points", nativeQuery = true)
    Long countUsersWithHigherPoints(@Param("points") Long points);
}


