package com.sarfarazcodes.productservice.exception;

public class DuplicateProductSkuException extends RuntimeException{
    public DuplicateProductSkuException(String message) {
        super(message);
    }
}
