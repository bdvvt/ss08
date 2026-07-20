package com.example.ss08.exceptions;

import com.example.ss08.models.dto.wrapper.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<?> handleValidException(MethodArgumentNotValidException ex) {
        Map<String, String> errors = new HashMap<>();
        ex.getFieldErrors().forEach(
                err -> {
                    errors.put(
                            err.getField(),
                            err.getDefaultMessage()

                    );
                }
        );

        return ResponseEntity.badRequest().body(
                ApiResponse.builder()
                        .status("ERROR")
                        .message("Validation Failed")
                        .data(errors)
                        .build()
        );

    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<?> handleNotFoundException(NotFoundException ex) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(
                ApiResponse.builder()
                        .status("ERROR")
                        .message("Not Found")
                        .data(ex.getMessage())
                        .build()
        );
    }
}
