package com.devarena.entity;

import com.devarena.enums.QuoteCategory;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "quotes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Quote {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private QuoteCategory category;

    @Column(nullable = false, length = 1000)
    private String text;

    @Column(nullable = false)
    private String author;
}
