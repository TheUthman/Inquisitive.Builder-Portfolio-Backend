package com.inquisitivebuilder.Portfolio.common;

import java.time.Instant;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
class ApiExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    ResponseEntity<?> validation(MethodArgumentNotValidException ex) { return error(HttpStatus.BAD_REQUEST, "Validation failed"); }
    @ExceptionHandler(AccessDeniedException.class)
    ResponseEntity<?> forbidden(AccessDeniedException ex) { return error(HttpStatus.FORBIDDEN, "Access denied"); }
    @ExceptionHandler(IllegalArgumentException.class)
    ResponseEntity<?> notFound(IllegalArgumentException ex) { return error(HttpStatus.NOT_FOUND, ex.getMessage()); }
    @ExceptionHandler(ConflictException.class)
    ResponseEntity<?> conflict(ConflictException ex) { return error(HttpStatus.CONFLICT, ex.getMessage()); }
    @ExceptionHandler(RateLimitException.class)
    ResponseEntity<?> rateLimited(RateLimitException ex) { return error(HttpStatus.TOO_MANY_REQUESTS, "Too many requests. Please try again later."); }
    private ResponseEntity<Map<String, Object>> error(HttpStatus status, String message) {
        return ResponseEntity.status(status).body(Map.of("status", status.value(), "message", message, "timestamp", Instant.now().toString()));
    }
}
