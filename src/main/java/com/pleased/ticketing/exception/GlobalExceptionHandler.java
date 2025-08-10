package com.pleased.ticketing.exception;

import com.nimbusds.jose.JOSEException;
import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static com.pleased.ticketing.common.ExceptionMessages.INTERNAL_SERVER_ERROR;
import static com.pleased.ticketing.common.LogMessages.AUTHENTICATION_FAILED;
import static com.pleased.ticketing.common.LogMessages.CONSTRAINT_VIOLATION;
import static com.pleased.ticketing.common.LogMessages.INTERNAL_SERVER_ERROR_DURING_TOKEN_GENERATION_OR_I_O_OPERATION;
import static com.pleased.ticketing.common.LogMessages.UNEXPECTED_ERROR_OCCURRED;
import static com.pleased.ticketing.common.LogMessages.VALIDATION_ERROR;

@Slf4j
@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(AuthenticationException.class)
    public ResponseEntity<Void> handleAuthenticationException(AuthenticationException ex) {
        log.warn(AUTHENTICATION_FAILED, ex.getMessage());
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> handleValidationExceptions(MethodArgumentNotValidException ex) {
        log.warn(VALIDATION_ERROR, ex.getMessage());

        Map<String, String> errors = new HashMap<>();
        ex.getBindingResult().getFieldErrors().forEach(error ->
                errors.put(error.getField(), error.getDefaultMessage()));

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler(ConstraintViolationException.class)
    public ResponseEntity<Map<String, String>> handleConstraintViolationException(ConstraintViolationException ex) {
        log.warn(CONSTRAINT_VIOLATION, ex.getMessage());

        Map<String, String> errors = new HashMap<>();
        ex.getConstraintViolations().forEach(violation ->
                errors.put(violation.getPropertyPath().toString(), violation.getMessage()));

        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler({JOSEException.class, IOException.class})
    public ResponseEntity<Void> handleTokenGenerationOrIOExceptions(Exception ex) {
        log.error(INTERNAL_SERVER_ERROR_DURING_TOKEN_GENERATION_OR_I_O_OPERATION, ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGenericException(Exception ex) {
        log.error(UNEXPECTED_ERROR_OCCURRED, ex);
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(INTERNAL_SERVER_ERROR);
    }
}


