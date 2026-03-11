package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class ImageNotFoundException extends ServiceException {
    public ImageNotFoundException(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }
}
