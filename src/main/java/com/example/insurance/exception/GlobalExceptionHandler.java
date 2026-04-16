package com.example.insurance.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.example.insurance.constant.Error;
import com.example.insurance.dto.response.ApiResponse;

import jakarta.validation.ConstraintViolationException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler({BadRequestException.class, ConstraintViolationException.class})
  public ResponseEntity<ApiResponse<Void>> handleBadRequest(Exception ex) {
    log.error("Bad request exception: {}", ex.getMessage(), ex);
    return new ResponseEntity<>(ApiResponse.error(Error.BAD_REQUEST), HttpStatus.BAD_REQUEST);
  }

  @ExceptionHandler(UnauthorizedException.class)
  public ResponseEntity<ApiResponse<Void>> handleUnauthorized(UnauthorizedException ex) {
    log.error("Unauthorized exception: {}", ex.getMessage(), ex);
    return new ResponseEntity<>(ApiResponse.error(Error.UNAUTHORIZED), HttpStatus.UNAUTHORIZED);
  }

  @ExceptionHandler(AccessDeniedException.class)
  public ResponseEntity<ApiResponse<Void>> handleAccessDenied(AccessDeniedException ex) {
    log.error("Access denied exception: {}", ex.getMessage(), ex);
    return new ResponseEntity<>(ApiResponse.error(Error.ACCESS_DENIED), HttpStatus.FORBIDDEN);
  }

  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<ApiResponse<Void>> handleResourceNotFound(ResourceNotFoundException ex) {
    log.error("Resource not found exception: {}", ex.getMessage(), ex);
    return new ResponseEntity<>(ApiResponse.error(Error.RESOURCE_NOT_FOUND), HttpStatus.NOT_FOUND);
  }

  @ExceptionHandler(ResourceAlreadyExistsException.class)
  public ResponseEntity<ApiResponse<Void>> handleResourceAlreadyExists(
      ResourceAlreadyExistsException ex) {
    log.error("Resource already exists exception: {}", ex.getMessage(), ex);
    return new ResponseEntity<>(
        ApiResponse.error(Error.RESOURCE_ALREADY_EXISTS), HttpStatus.CONFLICT);
  }

  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ApiResponse<Void>> handleIllegalArgument(IllegalArgumentException ex) {
    log.error("Illegal argument exception: {}", ex.getMessage(), ex);
    return new ResponseEntity<>(
        ApiResponse.error(Error.ARGUMENT_NOT_VALID), HttpStatus.UNPROCESSABLE_ENTITY);
  }

  @ExceptionHandler(MethodArgumentNotValidException.class)
  public ResponseEntity<ApiResponse<List<Map<String, String>>>> handleValidation(
      MethodArgumentNotValidException ex) {
    List<Map<String, String>> details =
        ex.getBindingResult().getAllErrors().stream()
            .map(
                error -> {
                  Map<String, String> errorDetail = new HashMap<>();
                  errorDetail.put(
                      "field", ((org.springframework.validation.FieldError) error).getField());
                  errorDetail.put("message", error.getDefaultMessage());
                  return errorDetail;
                })
            .collect(Collectors.toList());

    log.error("Validation failed: {}", ex.getMessage(), ex);

    return new ResponseEntity<>(
        ApiResponse.error(Error.ARGUMENT_NOT_VALID, details), HttpStatus.UNPROCESSABLE_ENTITY);
  }

  @ExceptionHandler(ResourceLockedException.class)
  public ResponseEntity<ApiResponse<Void>> handleResourceLocked(ResourceLockedException ex) {
    log.error("Resource locked exception: {}", ex.getMessage(), ex);
    return new ResponseEntity<>(ApiResponse.error(Error.RESOURCE_LOCKED), HttpStatus.LOCKED);
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiResponse<Void>> handleGenericException(Exception ex) {
    log.error("Unhandled exception occurred: {}", ex.getMessage(), ex);
    return new ResponseEntity<>(
        ApiResponse.error(Error.INTERNAL_SERVER), HttpStatus.INTERNAL_SERVER_ERROR);
  }

  @ExceptionHandler(ServiceTimeoutException.class)
  public ResponseEntity<ApiResponse<Void>> handleServiceTimeout(ServiceTimeoutException ex) {
    log.error("Service timeout exception: {}", ex.getMessage(), ex);
    return new ResponseEntity<>(
        ApiResponse.error(Error.SERVICE_TIMEOUT), HttpStatus.GATEWAY_TIMEOUT);
  }
}
