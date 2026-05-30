package com.vcube.CRS.Exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;


@RestControllerAdvice
public class GlobalExceptionHandler {
	
	
	@ExceptionHandler(ResourceNotFoundException.class)
	public ResponseEntity<ErrorResponse> resourceNotFound(
			ResourceNotFoundException ex){
		
		ErrorResponse error=new ErrorResponse(
				LocalDateTime.now(),HttpStatus.NOT_FOUND.value(),
				"NOT_FOUND",
				ex.getMessage()
				);
		
		return new ResponseEntity<>(error,HttpStatus.NOT_FOUND);
	}

}
