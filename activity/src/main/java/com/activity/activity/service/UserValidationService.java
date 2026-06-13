package com.activity.activity.service;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@Service
@RequiredArgsConstructor
public class UserValidationService {

    private final WebClient userValidationWebClient;

    public Boolean validateUser(String userId) {

        try {
            return userValidationWebClient
                    .get()
                    .uri("/api/users/validate/{userId}", userId)
                    .retrieve()
                    .bodyToMono(Boolean.class)
                    .block();
        } catch(WebClientResponseException ex) {
            if(ex.getStatusCode() == HttpStatus.NOT_FOUND) {
                throw new RuntimeException("user not found");
            }
        }
      return false;
    }

}
