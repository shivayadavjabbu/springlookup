package com.lookup.springlookup.exception;

import java.time.LocalDateTime;

public class ApiErrorResponse {
	
	private LocalDateTime localDateTime; 
	
	private String path; 
	
	private String error; 
	
	private String message; 
	
	private int status;

	public LocalDateTime getLocalDateTime() {
		return localDateTime;
	}


	public String getPath() {
		return path;
	}


	public String getError() {
		return error;
	}

	public String getMessage() {
		return message; 
	}
	
	public int getStatus() {
		return status;
	}


	public ApiErrorResponse(LocalDateTime localDateTime, String path, String error, String message, int status) {
		super();
		this.localDateTime = localDateTime;
		this.path = path;
		this.error = error;
		this.message = message;
		this.status = status;
	} 

}
