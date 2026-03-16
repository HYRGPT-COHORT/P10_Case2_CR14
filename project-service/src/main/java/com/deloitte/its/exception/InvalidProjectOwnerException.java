package com.deloitte.its.exception;

public class InvalidProjectOwnerException extends RuntimeException {

    public InvalidProjectOwnerException(String message) {
        super(message);
    }
}