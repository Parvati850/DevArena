package com.devarena.service;

import com.devarena.dto.PuzzleResultDTO;
import com.devarena.dto.PuzzleSubmissionDTO;
import com.devarena.entity.Level;
import com.devarena.entity.PlayerProgress;
import com.devarena.entity.Puzzle;
import com.devarena.entity.User;
import com.devarena.enums.AchievementType;
import com.devarena.enums.QuoteCategory;
import com.devarena.repository.LevelRepository;
import com.devarena.repository.PlayerProgressRepository;
import com.devarena.repository.PuzzleRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class GameEngineService {

    private final PlayerProgressRepository progressRepository;
    private final PuzzleRepository puzzleRepository;
    private final LevelRepository levelRepository;
    private final AchievementEngineService achievementEngine;
    private final QuoteManagerService quoteManager;

    @Transactional
    public PuzzleResultDTO processPuzzleSubmission(User user, PuzzleSubmissionDTO submission) {
        PlayerProgress progress = progressRepository.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Progress not found"));

        Puzzle puzzle = puzzleRepository.findById(submission.getPuzzleId())
                .orElseThrow(() -> new RuntimeException("Puzzle not found"));

        boolean isCorrect = puzzle.getExpectedAnswer().trim().equalsIgnoreCase(submission.getAnswer().trim());

        List<AchievementType> potentialAchievements = new ArrayList<>();
        int xpEarned = 0;
        String quoteText = null;

        if (isCorrect) {
            xpEarned = puzzle.getRewardXp();
            progress.setTotalXp(progress.getTotalXp() + xpEarned);

            potentialAchievements.add(AchievementType.LOGIC_MASTER);
            if (progress.getTotalXp() >= 500) {
                potentialAchievements.add(AchievementType.WISDOM_SEEKER);
            }

            // Check if Level Unlock is needed
            Optional<Level> nextLevel = levelRepository.findByOrderIndex(progress.getCurrentLevel().getOrderIndex() + 1);
            if (nextLevel.isPresent() && progress.getTotalXp() >= nextLevel.get().getRequiredXp()) {
                progress.setCurrentLevel(nextLevel.get());
                potentialAchievements.add(AchievementType.EXPLORER);
            }

            var quote = quoteManager.getRandomQuote(QuoteCategory.ENCOURAGEMENT);
            quoteText = quote != null ? quote.getText() + " - " + quote.getAuthor() : "Great Job!";
        } else {
            // Failure XP
            xpEarned = 10;
            progress.setTotalXp(progress.getTotalXp() + xpEarned);
            
            var quote = quoteManager.getRandomQuote(QuoteCategory.PERSISTENCE);
            quoteText = quote != null ? quote.getText() + " - " + quote.getAuthor() : "Keep trying!";
            potentialAchievements.add(AchievementType.NEVER_GIVE_UP);
        }

        progressRepository.save(progress);

        List<String> unlockedAchievements = achievementEngine.unlockAchievementsForUser(user, potentialAchievements);

        return PuzzleResultDTO.builder()
                .correct(isCorrect)
                .xpEarned(xpEarned)
                .totalXp(progress.getTotalXp())
                .message(isCorrect ? "Correct!" : "Incorrect.")
                .achievementsUnlocked(unlockedAchievements)
                .quote(quoteText)
                .build();
    }
}
