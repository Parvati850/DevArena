package com.devarena.service;

import com.devarena.entity.Achievement;
import com.devarena.entity.User;
import com.devarena.entity.UserAchievement;
import com.devarena.enums.AchievementType;
import com.devarena.repository.AchievementRepository;
import com.devarena.repository.UserAchievementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AchievementEngineService {

    private final AchievementRepository achievementRepository;
    private final UserAchievementRepository userAchievementRepository;

    @Transactional
    public List<String> unlockAchievementsForUser(User user, List<AchievementType> potentialTypes) {
        List<String> unlockedNames = new ArrayList<>();

        for (AchievementType type : potentialTypes) {
            achievementRepository.findByType(type).ifPresent(achievement -> {
                if (!userAchievementRepository.existsByUserAndAchievement(user, achievement)) {
                    UserAchievement ua = UserAchievement.builder()
                            .user(user)
                            .achievement(achievement)
                            .build();
                    userAchievementRepository.save(ua);
                    unlockedNames.add(achievement.getName());
                }
            });
        }
        return unlockedNames;
    }
}
