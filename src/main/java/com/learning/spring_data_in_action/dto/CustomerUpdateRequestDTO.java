package com.learning.spring_data_in_action.dto;

public record CustomerUpdateRequestDTO(

		String firstName,

		String lastName,
		String email,

		String address) {
}