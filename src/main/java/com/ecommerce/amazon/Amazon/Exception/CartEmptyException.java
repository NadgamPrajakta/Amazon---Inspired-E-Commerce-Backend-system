package com.ecommerce.amazon.Amazon.Exception;

@SuppressWarnings("serial")
public class CartEmptyException extends RuntimeException {

    public CartEmptyException(String message) {
        super(message);
    }
}
