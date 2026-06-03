package com.learning.spring_data_in_action.idempotency;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface IdempotencyRepository extends JpaRepository<IdempotencyRecord, Long> {

	Optional<IdempotencyRecord> findByIdempotencyKey(String key);
}