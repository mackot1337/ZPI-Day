package com.example.zpi.exception;

public class ResourceNotFoundException extends RuntimeException {

    public ResourceNotFoundException(String resourceName, String fieldName, Long fieldValue) {
        super("Nie znaleziono edycji ZPI-Day.");
    }
}
