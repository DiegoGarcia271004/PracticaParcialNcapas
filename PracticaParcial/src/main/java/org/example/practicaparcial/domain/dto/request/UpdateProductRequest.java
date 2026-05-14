package org.example.practicaparcial.domain.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import org.example.practicaparcial.domain.enums.Category;

import java.math.BigDecimal;

//FIXME: verificar que esten bien las validaciones
public record UpdateProductRequest(
        @NotBlank
        @NotNull
        Long id,

        @NotBlank
        String name,

        String description,

        @NotBlank
        @Positive
        BigDecimal price,

        @NotBlank
        @PositiveOrZero
        Integer quantity,

        @NotBlank
        Boolean available,

        @NotBlank
        Category category
){}
