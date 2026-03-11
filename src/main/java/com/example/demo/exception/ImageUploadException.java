package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class ImageUploadException extends ServiceException {
    public ImageUploadException(String message) {
        super(HttpStatus.INTERNAL_SERVER_ERROR, message);
    }
}
