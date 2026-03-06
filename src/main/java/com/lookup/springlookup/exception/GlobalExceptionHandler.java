package com.lookup.springlookup.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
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
}
