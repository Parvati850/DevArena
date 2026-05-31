package com.devarena.repository;

import com.devarena.entity.Level;
import com.devarena.entity.Puzzle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface PuzzleRepository extends JpaRepository<Puzzle, Long> {
    List<Puzzle> findByLevel(Level level);
    List<Puzzle> findByLevelId(Long levelId);
}
