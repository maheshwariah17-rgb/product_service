package com.ecomm.exception;

import org.springframework.http.HttpStatus;

public class AppException extends RuntimeException{

	private HttpStatus httpStatus;
	
	public HttpStatus getHttpStatus() {
		return this.httpStatus;
	}
	
	public AppException(String message,HttpStatus httpStatus) {
		super(message);
		this.httpStatus=httpStatus;
	}
}
