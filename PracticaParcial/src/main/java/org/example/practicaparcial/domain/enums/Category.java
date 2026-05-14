package org.example.practicaparcial.domain.enums;

import com.fasterxml.jackson.annotation.JsonCreator;
import org.example.practicaparcial.shared.exception.InvalidEnumException;

import java.util.Arrays;

public enum Category {
    DRINK,
    FOOD,
    DESSERT,
    INGREDIENT;

    @JsonCreator
    public static Category fromValue(String category) {
        for (Category c: values()){
            if (c.name().equalsIgnoreCase(category)) {
                return c;
            }
        }

        throw new InvalidEnumException(
                "Valor inválido para Status: '" + category + "'. Valores aceptados: " + Arrays.toString(values())
        );
    }
}
