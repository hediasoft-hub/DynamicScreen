package com.hediaSoft.dynamicScreen.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.BAD_REQUEST)
public class InvalidDatabaseConnectionException extends RuntimeException {
    public InvalidDatabaseConnectionException(String message, Throwable cause) {
        super(message, cause);
    }
}
