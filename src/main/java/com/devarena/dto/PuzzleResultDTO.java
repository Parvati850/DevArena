package com.devarena.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PuzzleResultDTO {
    private boolean correct;
    private String message;
    private Integer xpEarned;
    private Integer totalXp;
    private List<String> achievementsUnlocked;
    private String quote;
}
