package com.devarena.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "player_progress")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PlayerProgress {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "current_level_id", nullable = false)
    private Level currentLevel;

    @Column(nullable = false)
    private Integer totalXp;
}
