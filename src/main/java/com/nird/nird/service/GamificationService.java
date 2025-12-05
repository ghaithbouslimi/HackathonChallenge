package com.nird.nird.service;

import com.nird.nird.entity.*;
import com.nird.nird.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Date;

@Service
public class GamificationService {

    private final UserRepository userRepo;
    private final BadgeRepository badgeRepo;
    private final UserBadgeRepository userBadgeRepo;
    private final ChallengeRepository challengeRepo;
    private final UserChallengeRepository userChallengeRepo;

    public GamificationService(UserRepository userRepo,
                               BadgeRepository badgeRepo,
                               UserBadgeRepository userBadgeRepo,
                               ChallengeRepository challengeRepo,
                               UserChallengeRepository userChallengeRepo) {
        this.userRepo = userRepo;
        this.badgeRepo = badgeRepo;
        this.userBadgeRepo = userBadgeRepo;
        this.challengeRepo = challengeRepo;
        this.userChallengeRepo = userChallengeRepo;
    }

    @Transactional
    public void awardPoints(Long userId, int points) {
        User user = userRepo.findById(userId).orElseThrow();
        user.setPoints(user.getPoints() + points);
        userRepo.save(user);
    }

    @Transactional
    public void grantBadge(Long userId, String badgeType) {
        User user = userRepo.findById(userId).orElseThrow();

        Badge badge = badgeRepo.findAll()
                .stream()
                .filter(b -> b.getType().equalsIgnoreCase(badgeType))
                .findFirst()
                .orElseGet(() -> {
                    Badge newBadge = new Badge();
                    newBadge.setType(badgeType);
                    return badgeRepo.save(newBadge);
                });

        UserBadge userBadge = new UserBadge();
        userBadge.setUser(user);
        userBadge.setBadge(badge);
        userBadge.setAwardedAt(new Date());
        userBadgeRepo.save(userBadge);
    }

    @Transactional
    public Challenge createChallenge(String title, String description) {
        Challenge challenge = new Challenge();
        challenge.setTitle(title);
        challenge.setDescription(description);
        return challengeRepo.save(challenge);
    }

    @Transactional
    public void joinChallenge(Long userId, Long challengeId) {
        User user = userRepo.findById(userId).orElseThrow();
        Challenge challenge = challengeRepo.findById(challengeId).orElseThrow();

        UserChallenge uc = new UserChallenge();
        uc.setUser(user);
        uc.setChallenge(challenge);
        uc.setJoinedAt(new Date());
        uc.setCompleted(false);
        userChallengeRepo.save(uc);
    }

    @Transactional
    public void completeChallenge(Long userId, Long challengeId) {
        UserChallenge uc = userChallengeRepo.findAll()
                .stream()
                .filter(c -> c.getUser().getId().equals(userId) && c.getChallenge().getId().equals(challengeId))
                .findFirst()
                .orElseThrow();

        uc.setCompleted(true);
        uc.setCompletedAt(new Date());
        userChallengeRepo.save(uc);

        // Reward points automatically
        awardPoints(userId, 50);
    }
}
