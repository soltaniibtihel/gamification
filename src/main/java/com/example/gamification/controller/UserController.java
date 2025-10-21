package com.example.gamification.controller;

import com.example.gamification.dto.PointsChangeRequest;
import com.example.gamification.model.User;
import com.example.gamification.repository.UserRepository;
import com.example.gamification.service.PointsService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/api/v1/gamification")
public class UserController {
    private final UserRepository userRepository;
    private final PointsService pointsService;

    public UserController(UserRepository userRepository, PointsService pointsService) {
        this.userRepository = userRepository;
        this.pointsService = pointsService;
    }

    @GetMapping("/user/{id}")
    public ResponseEntity<User> getUser(@PathVariable Long id) {
        Optional<User> user = userRepository.findById(id);
        return user.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @GetMapping("/users/{userId}/points")
    public ResponseEntity<Long> getUserPoints(@PathVariable Long userId) {
        return ResponseEntity.ok(pointsService.getPoints(userId));
    }

    @PostMapping("/users/{userId}/points")
    public ResponseEntity<Long> addUserPoints(@PathVariable Long userId, @Valid @RequestBody PointsChangeRequest request) {
        Long newPoints = pointsService.addPoints(userId, request.getAmount(), request.getReason());
        return ResponseEntity.ok(newPoints);
    }
}


