package com.nird.nird.controllers;

import com.nird.nird.entity.Challenge;
import com.nird.nird.service.GamificationService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/gamification")
public class GamificationController {

    private final GamificationService service;

    public GamificationController(GamificationService service) {
        this.service = service;
    }

    // Award points to a user
    @PostMapping("/points/{userId}")
    public void awardPoints(@PathVariable Long userId, @RequestParam int points) {
        service.awardPoints(userId, points);
    }

    // Grant a badge to a user
    @PostMapping("/badge/{userId}")
    public void grantBadge(@PathVariable Long userId, @RequestParam String badgeType) {
        service.grantBadge(userId, badgeType);
    }

    // Create a new challenge
    @PostMapping("/challenge")
    public Challenge createChallenge(@RequestBody Challenge challenge) {
        return service.createChallenge(challenge.getTitle(), challenge.getDescription());
    }

    // Join a challenge
    @PostMapping("/challenge/{challengeId}/join/{userId}")
    public void joinChallenge(@PathVariable Long userId, @PathVariable Long challengeId) {
        service.joinChallenge(userId, challengeId);
    }

    // Complete a challenge
    @PostMapping("/challenge/{challengeId}/complete/{userId}")
    public void completeChallenge(@PathVariable Long userId, @PathVariable Long challengeId) {
        service.completeChallenge(userId, challengeId);
    }
}
