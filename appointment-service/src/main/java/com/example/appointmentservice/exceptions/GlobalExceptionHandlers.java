package com.example.appointmentservice.exceptions;

import feign.FeignException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandlers {

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<?> handleNotFound(
            ResourceNotFoundException ex) {

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(
                        ApiResponseError.createError(
                                HttpStatus.NOT_FOUND.value(),
                                ex.getMessage(),
                                "Resource Not Found"
                        )
                );
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidation(
            MethodArgumentNotValidException ex) {

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(
                fieldError -> errors.put(fieldError.getField(), fieldError.getDefaultMessage())
        );


        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(
                        ApiResponseError.createError(
                                HttpStatus.BAD_REQUEST.value(),
                                errors,
                                "Data failed"
                        )
                );
    }

    @ExceptionHandler(FeignException.class)
    public ResponseEntity<?> handleFeignException(FeignException ex) {
        return ResponseEntity
                .status(ex.status())
                .body(
                        ApiResponseError.createError(
                                ex.status(),
                                ex.contentUTF8(),
                                ex.getMessage()
                        )
                );
    }

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<?> handleException(ResponseStatusException ex) {
        return ResponseEntity
                .status(ex.getStatusCode().value())
                .body(
                        ApiResponseError.createError(
                                ex.getStatusCode().value(),
                                ex.getReason(),
                                ex.getMessage()
                        )
                );
    }
}