package com.learning.spring_data_in_action.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record CustomerResponseDTO(String uuid, String firstName, String lastName, String email, String address,LocalDateTime createdAt) {
	public CustomerResponseDTO(UUID id, String firstName, String lastName, String email, String address,LocalDateTime createdAt) {
		this(id.toString(), firstName, lastName, email, address,createdAt);

	}

}