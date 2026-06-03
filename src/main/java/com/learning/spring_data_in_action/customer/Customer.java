package com.learning.spring_data_in_action.customer;

import com.learning.spring_data_in_action.common.BaseEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;


@Entity
public class Customer extends BaseEntity {

	 @NotBlank(message = "First name is required")
     String firstName;

     @NotBlank(message = "Last name is required")
     String lastName;

     @Email(message = "Invalid email")
     @NotBlank(message = "Email is required")
     @Column(unique = true,nullable = false)
     String email;

     @NotBlank(message = "Address is required")
     String address;

	public Customer() {
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	};

}
