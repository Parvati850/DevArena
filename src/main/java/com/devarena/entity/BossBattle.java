package com.devarena.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "boss_battles")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BossBattle {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "level_id", nullable = false)
    private Level level;

    @Column(nullable = false)
    private String bossName;

    @Column(nullable = false)
    private Integer maxHealth;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "puzzle_id", nullable = false)
    private Puzzle puzzle;
}
