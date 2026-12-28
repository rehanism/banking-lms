package com.banking.lms.common.exception;

import java.time.LocalDateTime;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
	
	public ResponseEntity<Map<String, Object>> handleNotFound(ResourceNotFoundException ex){
		
		Map<String,Object> error = Map.of(
				"timestamp",LocalDateTime.now(),
				"status",404,
				"error","Not Found",
				"message",ex.getMessage()
				);
		
		return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
		
	}

}
