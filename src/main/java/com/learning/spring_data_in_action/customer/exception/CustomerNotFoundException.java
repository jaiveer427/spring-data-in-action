package com.learning.spring_data_in_action.customer.exception;

public class CustomerNotFoundException extends RuntimeException {

	
	public CustomerNotFoundException(String message) {
		super(message);
	}
}