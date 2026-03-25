package com.jobsphere.profiles_service.exception;


import com.jobsphere.profiles_service.context.UserContextHolder;
import com.jobsphere.profiles_service.dto.common.AppErrorResponse;
import org.springframework.dao.DataAccessException;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.Instant;

// Defines special type of Spring bean that handles exceptions globally for all controllers.
@RestControllerAdvice
public class GlobalExceptionHandler {

    //    This method will be called whenever TenantNotFoundException is thrown in your app.
    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<AppErrorResponse> handleTenantNotFound(ResourceNotFoundException ex){
        return build(HttpStatus.NOT_FOUND, "RESOURCE_NOT_FOUND", ex.getMessage());
    }

    @ExceptionHandler(InvalidCredentialsException.class)
    public ResponseEntity<AppErrorResponse> handleTenantNotFound(InvalidCredentialsException ex){
        return build(HttpStatus.UNAUTHORIZED, "AUTHENTICATION_FAILED", ex.getMessage());
    }

    @ExceptionHandler(DuplicateUserIdException.class)
    public ResponseEntity<AppErrorResponse> handleDuplicateDomain(DuplicateUserIdException ex){
        return build(HttpStatus.CONFLICT, "DUPLICATE_DOMAIN", ex.getMessage());
    }

    //    Catches all unhandled runtime exceptions
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<AppErrorResponse> handleRuntime(RuntimeException ex) {
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "INTERNAL_ERROR", ex.getMessage());
    }

    //    Catches errors from @Valid annotated DTOs
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<AppErrorResponse> handleValidation(MethodArgumentNotValidException ex) {
        String errors = ex.getBindingResult()
                .getFieldErrors()
                .stream()
                .map(err -> err.getField() + ": " + err.getDefaultMessage())
                .reduce((e1, e2) -> e1 + ", " + e2)
                .orElse(ex.getMessage());

        return build(HttpStatus.BAD_REQUEST, "VALIDATION_FAILED", errors);
    }

    //    Useful if someone tries to insert duplicate keys, violate foreign key constraints, etc.
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<AppErrorResponse> handleDbErrors(DataIntegrityViolationException ex) {

        String message = ex.getRootCause() != null
                ? ex.getRootCause().getMessage()
                : "Database constraint violation";

        return build(HttpStatus.CONFLICT, "DB_CONSTRAINT_VIOLATION", message);
    }


    //    Handles wrong HTTP methods like POST on a GET endpoint
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<AppErrorResponse> handleMethodNotAllowed(HttpRequestMethodNotSupportedException ex) {
        return build(HttpStatus.METHOD_NOT_ALLOWED, "METHOD_NOT_ALLOWED", ex.getMessage());
    }

    //    Fallback for all other exceptions - Catches anything else
//    Avoids leaking stack traces to the client
//    Always return structured ErrorResponse
    @ExceptionHandler(Exception.class)
    public ResponseEntity<AppErrorResponse> handleAll(Exception ex) {
        return build(HttpStatus.INTERNAL_SERVER_ERROR, "UNKNOWN_ERROR", ex.getMessage());
    }

    //    Global handling of SQL-related errors like
//    SQL syntax errors
//    Connection failures
//    Timeout errors
//    Driver-level exceptions
    @ExceptionHandler(DataAccessException.class)
    public ResponseEntity<AppErrorResponse> handleDataAccess(DataAccessException ex) {
        return build(
                HttpStatus.INTERNAL_SERVER_ERROR, "DATABASE_ERROR", "Database operation failed");
    }


    private ResponseEntity<AppErrorResponse> build(HttpStatus status, String code, String message){
        return ResponseEntity.status(status).body(
                AppErrorResponse.builder()
                        .errorCode(code)
                        .errorMessage(message)
                        .requestId(UserContextHolder.getUserContext().getRequestId())
                        .timestamp(Instant.now())
                        .build()
        );
    }
}
