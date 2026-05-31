package com.devarena.controller;

import com.devarena.dto.PuzzleResultDTO;
import com.devarena.dto.PuzzleSubmissionDTO;
import com.devarena.entity.User;
import com.devarena.service.GameEngineService;
import com.devarena.service.UserService;
import com.devarena.util.SecurityUtils;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import com.devarena.repository.PuzzleRepository;
import com.devarena.entity.Puzzle;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class GameController {

    private final GameEngineService gameEngineService;
    private final UserService userService;
    private final PuzzleRepository puzzleRepository;
    private final java.util.Random random = new java.util.Random();

    @GetMapping("/map")
    public String worldMap(Model model) {
        String username = SecurityUtils.getCurrentUsername();
        model.addAttribute("username", username);
        return "world-map";
    }
    
    @GetMapping("/character-selection")
    public String characterSelection() {
        return "character-selection";
    }

    @GetMapping("/level1")
    public String level1(Model model) {
        addRandomPuzzleToModel(model, 1L);
        return "level1";
    }

    @GetMapping("/level2")
    public String level2(Model model) {
        addRandomPuzzleToModel(model, 2L);
        return "level2";
    }

    @GetMapping("/level3")
    public String level3(Model model) {
        addRandomPuzzleToModel(model, 3L);
        return "level3";
    }

    @GetMapping("/boss-battle")
    public String bossBattle(Model model) {
        addRandomPuzzleToModel(model, 4L);
        return "boss-battle";
    }

    private void addRandomPuzzleToModel(Model model, Long levelId) {
        java.util.List<Puzzle> puzzles = puzzleRepository.findByLevelId(levelId);
        if (!puzzles.isEmpty()) {
            Puzzle selected = puzzles.get(random.nextInt(puzzles.size()));
            model.addAttribute("puzzle", selected);
        }
    }

    @GetMapping("/achievement-hall")
    public String achievementHall() {
        return "achievement-hall";
    }

    @GetMapping("/inventory")
    public String inventory() {
        return "inventory";
    }

    @GetMapping("/leaderboard")
    public String leaderboard() {
        return "leaderboard";
    }

    @GetMapping("/wisdom-scroll")
    public String wisdomScroll() {
        return "wisdom-scroll";
    }

    @GetMapping("/profile")
    public String profileDashboard(Model model) {
        String username = SecurityUtils.getCurrentUsername();
        User user = userService.findByUsername(username);
        model.addAttribute("user", user);
        return "profile";
    }

    @GetMapping("/level/{levelId}/puzzle/{puzzleId}")
    public String puzzleView(@PathVariable Long levelId, @PathVariable Long puzzleId, Model model) {
        model.addAttribute("puzzleId", puzzleId);
        return "puzzle";
    }

    @PostMapping("/api/puzzle/submit")
    @ResponseBody
    public ResponseEntity<PuzzleResultDTO> submitPuzzle(@RequestBody PuzzleSubmissionDTO submission) {
        String username = SecurityUtils.getCurrentUsername();
        User user = userService.findByUsername(username);
        PuzzleResultDTO result = gameEngineService.processPuzzleSubmission(user, submission);
        return ResponseEntity.ok(result);
    }
}
