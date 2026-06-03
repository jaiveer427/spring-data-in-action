package com.learning.spring_data_in_action.customer.mapper;

import java.time.LocalDateTime;
import java.util.UUID;

import com.learning.spring_data_in_action.customer.Customer;
import com.learning.spring_data_in_action.dto.CustomerRequestDTO;
import com.learning.spring_data_in_action.dto.CustomerResponseDTO;

public final class CustomerMapper {

	private CustomerMapper() {
	}

	public static Customer toEntity(CustomerRequestDTO request) {

		Customer customer = new Customer();

		customer.setFirstName(request.firstName());
		customer.setLastName(request.lastName());
		customer.setEmail(request.email());
		customer.setAddress(request.address());
		customer.setUuid(UUID.randomUUID());
		customer.setCreatedAt(LocalDateTime.now());
		customer.setCreatedBy("jaibir");
		return customer;
	}

	public static CustomerResponseDTO toResponse(Customer customer) {

		return new CustomerResponseDTO(customer.getUuid().toString(), customer.getFirstName(), customer.getLastName(),
				customer.getEmail(), customer.getAddress(),customer.getCreatedAt());
	}
}