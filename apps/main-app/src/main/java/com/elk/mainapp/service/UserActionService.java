package com.elk.mainapp.service;

import com.elk.mainapp.domain.UserAction;
import com.elk.mainapp.repository.UserActionRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.security.SecureRandom;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserActionService {
    private final Random random = new SecureRandom();
    private final UserActionRepository userActionRepository;
    private final RestTemplate restTemplate;

    @Value("${other-service.url:http://localhost:8081}")
    private String otherServiceUrl;

    public String randomAction() {
        long id = random.nextLong(5000);
        log.info("Generated Random Action ID: {}", id);
        UserAction action = userActionRepository.save(
                UserAction.builder()
                        .id(UUID.randomUUID())
                        .action("Action " + id)
                        .timestamp(java.time.Instant.now())
                        .build()
        );
        return action.getAction();
    }

    public void randomError() {
        long id = random.nextLong(5000);
        log.info("Generated Random Error ID: {}", id);
        UserAction action = userActionRepository.save(
                UserAction.builder()
                        .id(null) // Intentionally setting ID to null to cause an error
                        .action("Error " + id)
                        .timestamp(java.time.Instant.now())
                        .build()
        );
        throw new RuntimeException("Error Occurred: " + action.getAction());
    }

    public String randomCall() {
        log.info("Calling Other Service: {}", otherServiceUrl);
        String response = restTemplate.getForObject(otherServiceUrl + "/api/status-check", String.class);
        log.info("Response from Other Service: {}", response);
        UserAction action = userActionRepository.save(
                UserAction.builder()
                        .id(UUID.randomUUID())
                        .action("Call to Other Service and get response: " + response)
                        .timestamp(java.time.Instant.now())
                        .build()
        );
        return action.getAction();
    }

    public List<UserAction> getAllActions(Pageable pageable) {
        return userActionRepository.findAll(pageable).toList();
    }
}
