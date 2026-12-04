package com.campus.CampusTechHub.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(WorkShopNotFoundException.class)
    public ResponseEntity<ApiError> handleWorkShopNotFound(
            WorkShopNotFoundException exception,
            HttpServletRequest request
    ) {
        HttpStatus status = HttpStatus.NOT_FOUND;
        ApiError error = new ApiError(
                Instant.now(), status.value(), status.getReasonPhrase(),
                exception.getMessage(), request.getRequestURI()
        );
        return ResponseEntity.status(status).body(error);
    }

    public record ApiError(Instant timestamp, int status, String error, String message, String path) {}
}