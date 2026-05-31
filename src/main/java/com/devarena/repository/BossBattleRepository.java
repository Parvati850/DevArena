package com.devarena.repository;

import com.devarena.entity.BossBattle;
import com.devarena.entity.Level;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface BossBattleRepository extends JpaRepository<BossBattle, Long> {
    Optional<BossBattle> findByLevel(Level level);
}
