package com.example.demo.exception;

import org.springframework.http.HttpStatus;

public class MemberNotFoundException extends ServiceException{
    public MemberNotFoundException(String message) {
        super(HttpStatus.NOT_FOUND, message);
    }
}
