package com.userservice.user_service.controller;

import com.userservice.user_service.dto.UserRequest;
import com.userservice.user_service.dto.UserResponse;
import com.userservice.user_service.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

import java.net.URI;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> findUserProfile(@PathVariable String id) {
        return ResponseEntity.ok(userService.getUserProfile(id));
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@AuthenticationPrincipal Jwt jwt) {

        UserRequest request = UserRequest.builder()
                .id(jwt.getSubject())                          // Keycloak ID
                .email(jwt.getClaim("email"))                  // from token
                .firstName(jwt.getClaim("given_name"))         // from token
                .lastName(jwt.getClaim("family_name"))         // from token
                .build();

        UserResponse userResponse = userService.registerUser(request);
        URI location = URI.create("/api/users" + userResponse.getId());
        return ResponseEntity.created(location).body(userResponse);
    }

    @GetMapping("/validate/{userId}")
    public Boolean validateUser(@PathVariable String userId) {
        return userService.validateUser(userId);
    }

}
