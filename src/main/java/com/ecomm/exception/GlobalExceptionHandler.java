package com.ecomm.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.ecomm.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	@ExceptionHandler(AppException.class)
	public ResponseEntity<?> handleAppException(AppException exception){
		ApiResponse<Object> response=new ApiResponse<>(exception.getMessage(),null,exception.getHttpStatus());
		return new ResponseEntity<>(response,exception.getHttpStatus());
	}
	
	@ExceptionHandler(Exception.class)
	public ResponseEntity<?> handleGeneralException(Exception exception){
		ApiResponse<Object> response=new ApiResponse<Object>(exception.getMessage(),null,HttpStatus.INTERNAL_SERVER_ERROR);
		return new ResponseEntity<>(response,HttpStatus.INTERNAL_SERVER_ERROR);
	}

}
