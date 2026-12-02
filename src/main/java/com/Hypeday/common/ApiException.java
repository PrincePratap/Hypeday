package com.Hypeday.common;


import org.springframework.http.HttpStatus;

public class ApiException extends RuntimeException {

    private final HttpStatus status;

    public ApiException(HttpStatus status, String message) {
        super(message);          // RuntimeException stores the message
        this.status = status;
    }

    public HttpStatus getStatus() {
        return status;
    }
}
