package com.vantersea.contracts;

/** Raised when a business rule rejects a request. */
public class RuleViolation extends RuntimeException {
    public RuleViolation(String message) {
        super(message);
    }
}
