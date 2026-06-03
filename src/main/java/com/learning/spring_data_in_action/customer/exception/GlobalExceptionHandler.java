package com.learning.spring_data_in_action.customer.exception;

import java.time.LocalDateTime;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

	@ExceptionHandler(CustomerNotFoundException.class)
	public ResponseEntity<ApiError> handleNotFound(CustomerNotFoundException ex) {

		return ResponseEntity.status(HttpStatus.NOT_FOUND)
				.body(new ApiError(LocalDateTime.now(), HttpStatus.NOT_FOUND, "NOT FOUND", ex.getMessage()));
	}

	@ExceptionHandler(CustomerAlreadyExistsException.class)
	public ResponseEntity<ApiError> handleDuplicate(CustomerAlreadyExistsException ex) {

		return ResponseEntity.status(HttpStatus.CONFLICT)
				.body(new ApiError(LocalDateTime.now(),HttpStatus.CONFLICT, "CUSTOMER_ALREADY_EXISTS", ex.getMessage()));
	}
}