package org.example.practicaparcial.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import org.example.practicaparcial.domain.enums.Category;

public record GetProductRequest(
        @NotBlank
        Category category,
        @NotBlank
        Boolean available
) {
}
