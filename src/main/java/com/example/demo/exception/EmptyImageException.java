package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class EmptyImageException extends ServiceException {
    public EmptyImageException(String message) {
        super(HttpStatus.BAD_REQUEST, message);
    }
}
