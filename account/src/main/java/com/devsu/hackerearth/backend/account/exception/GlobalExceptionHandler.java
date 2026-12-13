package com.devsu.hackerearth.backend.account.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
  @ExceptionHandler(ResourceNotFoundException.class)
  public ResponseEntity<Map<String, String>> handleNotFound(ResourceNotFoundException ex) {
    Map<String, String> response = new HashMap<>();
    response.put("error", ex.getMessage());
    return new ResponseEntity<>(response, HttpStatus.NOT_FOUND);
  }
@ExceptionHandler(MethodArgumentNotValidException.class)
public ResponseEntity<Map<String,String>> handleValidationException(MethodArgumentNotValidException ex){
  Map<String,String> errors = new HashMap<>();
  ex.getBindingResult().getFieldErrors().forEach(error->errors.put(error.getField(),error.getDefaultMessage()));
  return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
}
@ExceptionHandler(IllegalArgumentException.class)
public ResponseEntity<Map<String,String>> handleIllegalArgument(IllegalArgumentException ex){
  Map<String,String> response = new HashMap<>();
  response.put("error",ex.getMessage());
  response.put("status","400");
  return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
}
@ExceptionHandler(Exception.class)
public ResponseEntity<Map<String, String>> handleGlobalException(Exception ex){
  Map<String, String> response = new HashMap<>();
  response.put("error","Server error please contact whit administrator");
  return new ResponseEntity<>(response, HttpStatus.INTERNAL_SERVER_ERROR);
}
@ExceptionHandler(InsufficientBalanceException.class)
public ResponseEntity<Map<String,String>> handleInsufficientBalance(InsufficientBalanceException ex){
  Map<String ,String> response = new HashMap<>();
  response.put("error", ex.getMessage());
  return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
}


}
