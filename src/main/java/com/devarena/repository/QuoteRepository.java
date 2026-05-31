package com.devarena.repository;

import com.devarena.entity.Quote;
import com.devarena.enums.QuoteCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface QuoteRepository extends JpaRepository<Quote, Long> {
    List<Quote> findByCategory(QuoteCategory category);
}
