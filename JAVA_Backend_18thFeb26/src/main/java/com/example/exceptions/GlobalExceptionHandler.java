package com.example.exception;

import java.util.Date;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler {

    @ExceptionHandler(com.example.exception.ResourceNotFoundException.class)
    public ResponseEntity<com.example.exception.ErrorDetails> handleResourceNotFoundException(
            com.example.exception.ResourceNotFoundException ex, WebRequest request) {

        com.example.exception.ErrorDetails errorDetails = new com.example.exception.ErrorDetails(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(errorDetails, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<com.example.exception.ErrorDetails> handleGlobalException(
            Exception ex, WebRequest request) {

        com.example.exception.ErrorDetails errorDetails = new com.example.exception.ErrorDetails(
                new Date(),
                ex.getMessage(),
                request.getDescription(false)
        );

        return new ResponseEntity<>(errorDetails, HttpStatus.INTERNAL_SERVER_ERROR);
    }
}
