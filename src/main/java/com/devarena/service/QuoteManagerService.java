package com.devarena.service;

import com.devarena.entity.Quote;
import com.devarena.enums.QuoteCategory;
import com.devarena.repository.QuoteRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuoteManagerService {

    private final QuoteRepository quoteRepository;
    private final HttpSession httpSession;
    private final Random random = new Random();

    private static final String SEEN_QUOTES_SESSION_KEY = "seenQuotes";

    @SuppressWarnings("unchecked")
    public Quote getRandomQuote(QuoteCategory category) {
        List<Quote> allQuotes = quoteRepository.findByCategory(category);
        if (allQuotes.isEmpty()) {
            return null;
        }

        List<Long> seenQuoteIds = (List<Long>) httpSession.getAttribute(SEEN_QUOTES_SESSION_KEY);
        if (seenQuoteIds == null) {
            seenQuoteIds = new ArrayList<>();
        }

        // Filter out seen quotes
        List<Long> finalSeenQuoteIds = seenQuoteIds;
        List<Quote> availableQuotes = allQuotes.stream()
                .filter(q -> !finalSeenQuoteIds.contains(q.getId()))
                .collect(Collectors.toList());

        // If all quotes in this category have been seen, reset the seen list so we don't run out
        if (availableQuotes.isEmpty()) {
            availableQuotes = allQuotes;
            seenQuoteIds.clear(); 
        }

        Quote selectedQuote = availableQuotes.get(random.nextInt(availableQuotes.size()));
        
        seenQuoteIds.add(selectedQuote.getId());
        
        // Cap the memory usage to the last 50 seen quotes
        if (seenQuoteIds.size() > 50) {
            seenQuoteIds.remove(0);
        }
        
        httpSession.setAttribute(SEEN_QUOTES_SESSION_KEY, seenQuoteIds);

        return selectedQuote;
    }
}
