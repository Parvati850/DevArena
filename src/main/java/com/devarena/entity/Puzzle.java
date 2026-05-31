package com.devarena.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "puzzles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Puzzle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "level_id", nullable = false)
    private Level level;

    @Column(nullable = false)
    private String title;

    @Column(nullable = false, length = 2000)
    private String description;

    @Column(nullable = false)
    private String puzzleType;

    @Column(nullable = false, length = 1000)
    private String expectedAnswer;

    @Column(nullable = false)
    private Integer rewardXp;
}
