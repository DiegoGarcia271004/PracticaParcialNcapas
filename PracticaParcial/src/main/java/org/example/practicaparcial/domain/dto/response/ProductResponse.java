package org.example.practicaparcial.domain.dto.response;

import org.example.practicaparcial.domain.enums.Category;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        String description,
        BigDecimal price,
        Integer quantity,
        Boolean available,
        Category category
) {}
