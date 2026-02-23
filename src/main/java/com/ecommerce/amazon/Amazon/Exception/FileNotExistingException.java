package com.ecommerce.amazon.Amazon.Exception;

public class FileNotExistingException extends RuntimeException {
    public FileNotExistingException(String message) {
        super(message);
    }
}