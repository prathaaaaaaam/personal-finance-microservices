package com.pratham.transaction.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.Map;

@Service
public class UserClient {

    @Value("${user.service.base-url:http://localhost:8081}")
    private String userServiceBaseUrl;

    private final RestTemplate restTemplate = new RestTemplate();

    /**
     * Reads /api/users/me from user-service with the same JWT token and returns the user id.
     * This demonstrates REST-based microservice communication.
     */
    public Long getCurrentUserId(Authentication authentication) {
        if (authentication == null) {
            throw new IllegalStateException("No authentication present");
        }

        String jwt = (String) authentication.getCredentials();
        if (jwt == null) {
            // In our SecurityConfig we don't set credentials, so in practice
            // you would forward the raw header instead. For simplicity in this demo,
            // we assume the client sends the same token to user-service.
        }

        String url = userServiceBaseUrl + "/api/users/me";
        HttpHeaders headers = new HttpHeaders();
        // In a real scenario, copy the Authorization header from the incoming request
        // Here we just assume the client already has valid token
        headers.set("Authorization", "Bearer " + "REPLACE_WITH_TOKEN_IN_REAL_FLOW");
        HttpEntity<Void> entity = new HttpEntity<>(headers);

        ResponseEntity<Map> response = restTemplate.exchange(url, HttpMethod.GET, entity, Map.class);
        Map body = response.getBody();
        Number id = (Number) body.get("id");
        return id.longValue();
    }
}
