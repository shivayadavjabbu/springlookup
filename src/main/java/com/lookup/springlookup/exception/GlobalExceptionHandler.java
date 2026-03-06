package com.lookup.springlookup.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ApiErrorResponse> userNotFound(
			UserNotFoundException ex, 
			HttpServletRequest request){
		ApiErrorResponse error =
                new ApiErrorResponse(
                        LocalDateTime.now(),
                        request.getRequestURI(),
                        "USER_NOT_FOUND",
                        ex.getMessage(),
                        HttpStatus.NOT_FOUND.value());
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error); 
	}
	
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<?> handleValidationException(
	        MethodArgumentNotValidException ex,
	        HttpServletRequest request) {

	    List<String> errors = ex.getBindingResult()
	            .getFieldErrors()
	            .stream()
	            .map(error -> error.getField() + ": " + error.getDefaultMessage())
	            .toList();

	    Map<String, Object> response = new HashMap<>();
	    response.put("timestamp", LocalDateTime.now());
	    response.put("status", 400);
	    response.put("errors", errors);
	    response.put("path", request.getRequestURI());

	    return ResponseEntity.badRequest().body(response);
	}
}
