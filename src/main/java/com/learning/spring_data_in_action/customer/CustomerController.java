package com.learning.spring_data_in_action.customer;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.learning.spring_data_in_action.dto.CustomerRequestDTO;
import com.learning.spring_data_in_action.dto.CustomerResponseDTO;
import com.learning.spring_data_in_action.dto.CustomerUpdateRequestDTO;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

	private final CustomerService custService;

	public CustomerController(CustomerService custService) {
		this.custService = custService;
	}

	@GetMapping()
	public ResponseEntity<List<CustomerResponseDTO>> getCustomerData() {
		return ResponseEntity.ok(custService.getAll());
	}

	@GetMapping("/by-email")
	public ResponseEntity<CustomerResponseDTO> getCustomerByEmail(@RequestParam String email) {
		return ResponseEntity.ok(custService.getByEmail(email));
	}

	@PostMapping
	public ResponseEntity<CustomerResponseDTO> createCutomer(@RequestHeader("Idempotency-Key") String idempotencyKey,
			@Valid @RequestBody CustomerRequestDTO dto) {

		CustomerResponseDTO customer = custService.create(idempotencyKey, dto);

		return ResponseEntity.status(HttpStatus.CREATED).body(customer);

	}

	@PutMapping("/{uuid}")
	public CustomerResponseDTO updateCustomer(

			@PathVariable UUID uuid,

			@RequestBody CustomerUpdateRequestDTO request) {

		return custService.update(uuid, request);
	}

}
