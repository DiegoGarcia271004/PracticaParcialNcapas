package org.example.practicaparcial.domain.dto.request;

import jakarta.validation.constraints.NotBlank;

public record DeleteProductRequest(
        @NotBlank
        Long id
) {
}
