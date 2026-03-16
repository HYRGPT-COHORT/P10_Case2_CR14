package com.deloitte.its.exception;

public class ProjectNotFoundException extends RuntimeException {
    public ProjectNotFoundException(String message) { super(message); }
}