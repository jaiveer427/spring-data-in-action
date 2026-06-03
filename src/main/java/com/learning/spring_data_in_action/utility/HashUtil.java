package com.learning.spring_data_in_action.utility;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Base64;

import org.springframework.stereotype.Component;

import tools.jackson.databind.ObjectMapper;

@Component
public class HashUtil {
	
	private final ObjectMapper objectMapper;
	public HashUtil(ObjectMapper objectMapper) {
		this.objectMapper=objectMapper;
		
	}

	public String generateHash(Object request) {

	    try {

	        String json =
	                objectMapper.writeValueAsString(
	                        request);

	        MessageDigest digest =
	                MessageDigest.getInstance(
	                        "SHA-256");

	        byte[] hash =
	                digest.digest(
	                        json.getBytes(
	                                StandardCharsets.UTF_8));

	        return Base64.getEncoder()
	                .encodeToString(hash);

	    } catch (Exception ex) {

	        throw new RuntimeException(ex);
	    }
	}
}