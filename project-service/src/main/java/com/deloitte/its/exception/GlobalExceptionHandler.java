package com.deloitte.its.exception;

import java.time.Instant;

import jakarta.servlet.http.HttpServletRequest;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.orm.ObjectOptimisticLockingFailureException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.deloitte.its.dto.ApiErrorDTO;

@RestControllerAdvice
public class GlobalExceptionHandler {

  @ExceptionHandler(ProjectNotFoundException.class)
  public ResponseEntity<ApiErrorDTO> handleNotFound(ProjectNotFoundException ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND)
        .body(build(HttpStatus.NOT_FOUND, ex.getMessage()));
  }

  @ExceptionHandler(DuplicateProjectNameException.class)
  public ResponseEntity<ApiErrorDTO> handleDuplicate(DuplicateProjectNameException ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.CONFLICT)
        .body(build(HttpStatus.CONFLICT, ex.getMessage()));
  }

  // Bad/missing JSON body, bad LocalDate like "2026-03-2" -> 400
  @ExceptionHandler(HttpMessageNotReadableException.class)
  public ResponseEntity<ApiErrorDTO> handleNotReadable(HttpMessageNotReadableException ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(build(HttpStatus.BAD_REQUEST, "Invalid or missing JSON request body"));
  }

  // Optimistic locking -> 409
  @ExceptionHandler(ObjectOptimisticLockingFailureException.class)
  public ResponseEntity<ApiErrorDTO> handleOptimisticLock(ObjectOptimisticLockingFailureException ex,
                                                          HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.CONFLICT)
        .body(build(HttpStatus.CONFLICT, "Conflict: resource was updated by another request"));
  }

  // For your validateDates IllegalArgumentException -> 400 (optional but recommended)
  @ExceptionHandler(IllegalArgumentException.class)
  public ResponseEntity<ApiErrorDTO> handleIllegalArg(IllegalArgumentException ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
        .body(build(HttpStatus.BAD_REQUEST, ex.getMessage()));
  }

  @ExceptionHandler(Exception.class)
  public ResponseEntity<ApiErrorDTO> handleGeneric(Exception ex, HttpServletRequest req) {
    return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
        .body(build(HttpStatus.INTERNAL_SERVER_ERROR, "Unexpected error occurred"));
  }
  
  @ExceptionHandler(InvalidProjectOwnerException.class)
  public ResponseEntity<ApiErrorDTO> handleInvalidOwner(InvalidProjectOwnerException ex) {

      ApiErrorDTO error = new ApiErrorDTO();
      error.setTimestamp(java.time.Instant.now());
      error.setStatus(org.springframework.http.HttpStatus.BAD_REQUEST.value());
      error.setError("Bad Request");
      error.setMessage(ex.getMessage());

      return ResponseEntity.badRequest().body(error);
  }

  
  

  private ApiErrorDTO build(HttpStatus status, String message) {
    ApiErrorDTO dto = new ApiErrorDTO();
    dto.setTimestamp(Instant.now());
    dto.setStatus(status.value());
    dto.setError(status.getReasonPhrase());
    dto.setMessage(message);
    return dto;
  }
}
