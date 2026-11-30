package com.karoai.exception;

import java.util.HashMap;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice 
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String,String>> handleIllegalArgument(
        IllegalArgumentException ex
    ){
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("Message",ex.getMessage()));
    }
    
    @ExceptionHandler (MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String,String>> handleValidation(
        MethodArgumentNotValidException ex
    ){  
        
        Map<String,String> errors= new HashMap<>();

        ex.getBindingResult().getFieldErrors().forEach(error->errors.put(error.getField(),error.getDefaultMessage()));


        return ResponseEntity.badRequest().body(errors);
    }

    @ExceptionHandler (UnauthorizedException.class)
    public ResponseEntity<Map<String,String>> handleUnauthorized(
        UnauthorizedException ex
    ){
        return ResponseEntity
            .status(HttpStatus.UNAUTHORIZED)
            .body(Map.of("Message",ex.getMessage()));
    }

    @ExceptionHandler (ResourceNotFoundException.class)
    public ResponseEntity <Map<String,String>> handleNotFound(
        ResourceNotFoundException ex
    ){
        return ResponseEntity
            .status(HttpStatus.NOT_FOUND)
            .body(Map.of(("message"),ex.getMessage()));
    }       

}
