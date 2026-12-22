package com.example.zpi.exception;

public class ReadFailedException extends RuntimeException {

    public ReadFailedException(String message) {
        super(message);
    }
}
