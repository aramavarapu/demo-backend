package com.pluralsight.demo.internship.exception;

public class DuplicateEmailException extends RuntimeException {
    public DuplicateEmailException(String email) {
        super("A candidate with the email " + email + " already exists.");
    }
}
