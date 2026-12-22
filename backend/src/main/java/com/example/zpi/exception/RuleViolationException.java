package com.example.zpi.exception;

import java.util.List;

public class RuleViolationException extends RuntimeException {

    private final List<String> errors;

    public RuleViolationException(List<String> errors) {
        super(String.join(" ", errors));
        this.errors = errors;
    }

    public List<String> getErrors() {
        return errors;
    }
}
