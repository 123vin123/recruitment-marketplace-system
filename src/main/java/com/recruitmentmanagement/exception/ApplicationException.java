package com.recruitmentmanagement.exception;

public class ApplicationException extends RuntimeException {
    public ApplicationException(String message, Exception ex) {
        super(message, ex);
    }
}
