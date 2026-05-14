package org.example.practicaparcial.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.example.practicaparcial.domain.enums.Category;

import java.math.BigDecimal;

public record CreateProductRequest(
        @NotBlank(message = "Debe de haber un nombre")
        String name,

        String description,

        @NotBlank
        @Positive(message = "El precio debe ser positivo")
        BigDecimal price,

        @NotBlank
        @PositiveOrZero(message = "La cantidad debe ser positiva o 0")
        Integer quantity,

        @NotBlank
        Boolean available,

        @NotBlank
        Category category
) {
}
