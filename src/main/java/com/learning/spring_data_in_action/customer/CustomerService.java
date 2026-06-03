package com.learning.spring_data_in_action.customer;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.learning.spring_data_in_action.customer.exception.CustomerNotFoundException;
import com.learning.spring_data_in_action.customer.mapper.CustomerMapper;
import com.learning.spring_data_in_action.dto.CustomerRequestDTO;
import com.learning.spring_data_in_action.dto.CustomerResponseDTO;
import com.learning.spring_data_in_action.dto.CustomerUpdateRequestDTO;
import com.learning.spring_data_in_action.idempotency.IdempotencyRecord;
import com.learning.spring_data_in_action.idempotency.IdempotencyRepository;
import com.learning.spring_data_in_action.utility.HashUtil;

import jakarta.transaction.Transactional;

@Service
public class CustomerService {
	private static final Logger logger = LoggerFactory.getLogger(CustomerService.class);
	private final CustomerRepository custRepo;
	private final IdempotencyRepository idempotencyRepository;
	private final HashUtil hashUtil;

	public CustomerService(CustomerRepository custRepo, IdempotencyRepository idempotencyRepository,
			HashUtil hashUtil) {
		this.custRepo = custRepo;
		this.idempotencyRepository = idempotencyRepository;
		this.hashUtil = hashUtil;
	}

	public List<CustomerResponseDTO> getAll() {
		return custRepo.findAll().stream().map(CustomerMapper::toResponse).toList();
	}

	public CustomerResponseDTO getByEmail(String email) {
		Customer customer = custRepo.findByEmail(email)
				.orElseThrow(() -> new CustomerNotFoundException("Customer not found with email: " + email));
		return CustomerMapper.toResponse(customer);
	}

	@Transactional
	public CustomerResponseDTO create(String idempotencyKey, CustomerRequestDTO request) {

		String requestHash = hashUtil.generateHash(request.toString());

		logger.info(" Request hash : {}", requestHash);

		Optional<IdempotencyRecord> existing = idempotencyRepository.findByIdempotencyKey(idempotencyKey);

		if (existing.isPresent()) {
			logger.info(" Existing hash : {}", existing.get().getRequestHash());

			if (!existing.get().getRequestHash().equals(requestHash)) {

				throw new RuntimeException("Idempotency key reused with different payload");
			}

			Customer customer = custRepo.findById(existing.get().getResourceId()).orElseThrow();

			return CustomerMapper.toResponse(customer);
		}

		Customer customer = CustomerMapper.toEntity(request);
		customer = custRepo.save(customer);

		IdempotencyRecord record = new IdempotencyRecord();

		record.setIdempotencyKey(idempotencyKey);

		record.setRequestHash(requestHash);

		record.setResourceType("CUSTOMER");

		record.setResourceId(customer.getId());

		record.setCreatedAt(LocalDateTime.now());

		idempotencyRepository.save(record);

		return CustomerMapper.toResponse(customer);

	}

	public CustomerResponseDTO update(UUID uuid, CustomerUpdateRequestDTO request) {
		Customer customer = custRepo.findByUuid(uuid)
				.orElseThrow(() -> new CustomerNotFoundException("Customer not found with uuid : "+ uuid));

		customer.setAddress(request.address());
		customer.setFirstName(request.firstName());
		customer.setLastName(request.lastName());
		customer.setEmail(request.email());
		customer.setUpdatedAt(LocalDateTime.now());
		customer.setUpdatedBy("Jaibir");
		return CustomerMapper.toResponse(custRepo.save(customer));

	}

}
