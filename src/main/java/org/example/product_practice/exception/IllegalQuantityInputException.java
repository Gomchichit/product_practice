package org.example.product_practice.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class IllegalQuantityInputException extends RuntimeException {
    public IllegalQuantityInputException(Long stock, Long quantity) {
        super("quantity: " + quantity + "  cannot be larger than stock: " + stock);
    }
}
