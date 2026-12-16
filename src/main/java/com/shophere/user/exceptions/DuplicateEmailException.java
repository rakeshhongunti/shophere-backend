package com.shophere.user.exceptions;

public class DuplicateEmailException extends RuntimeException {

    public DuplicateEmailException() {
        super("Email address is already registered");
    }
}
