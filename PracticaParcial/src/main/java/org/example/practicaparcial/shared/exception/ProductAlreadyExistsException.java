package org.example.practicaparcial.shared.exception;

import org.springframework.http.HttpStatus;

public class ProductAlreadyExistsException extends ApiException {
    public ProductAlreadyExistsException(String message) {
        super(message, HttpStatus.CONFLICT, "PRODUCT_ALREADY_EXISTS");
    }
}
