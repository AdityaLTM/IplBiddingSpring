package com.examly.springapp.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(PlayerAlreadyAssignedException.class)
    public ResponseEntity<?> handlerException(PlayerAlreadyAssignedException e){
        return ResponseEntity.status(500).body(e.getMessage());
    }

    @ExceptionHandler(ExceedsTeamBudgetException.class)
    public ResponseEntity<?> handlerException(ExceedsTeamBudgetException e){
        return ResponseEntity.status(500).body(e.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<?> handlerException(Exception e){
        return ResponseEntity.status(500).body(e.getMessage());
    }
}
