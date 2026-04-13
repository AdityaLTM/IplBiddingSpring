package com.examly.springapp.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(PlayerAlreadyAssignedException.class)
    public ResponseEntity<?> handlerPlayerAlreadyAssignedException(PlayerAlreadyAssignedException e)
}
