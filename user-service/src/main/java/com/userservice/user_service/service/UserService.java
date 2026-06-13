package com.userservice.user_service.service;

import com.userservice.user_service.dto.UserRequest;
import com.userservice.user_service.dto.UserResponse;
import com.userservice.user_service.entity.User;
import com.userservice.user_service.exception.NotFoundException;
import com.userservice.user_service.exception.UserAlreadyExistsException;
import com.userservice.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;


    public UserResponse getUserProfile(String id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("User with id " + id + " not found"));

        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        return userResponse;

    }

    public UserResponse registerUser(UserRequest userRequest) {

        Optional<User> userOpt = userRepository.findByEmail(userRequest.getEmail());
        if(userOpt.isPresent()) {
            throw new UserAlreadyExistsException("User with email " + userOpt.get().getEmail() + " already exists");
        }
        User userEntity = new User();
        userEntity.setFirstName(userRequest.getFirstName());
        userEntity.setLastName(userRequest.getLastName());
        userEntity.setEmail(userRequest.getEmail());
        userEntity.setPassword(userRequest.getPassword());

        User user = userRepository.save(userEntity);

        UserResponse userResponse = new UserResponse();
        userResponse.setId(user.getId());
        userResponse.setFirstName(user.getFirstName());
        userResponse.setLastName(user.getLastName());
        userResponse.setEmail(user.getEmail());
        return userResponse;
    }

    public Boolean validateUser(String userId) {
        return userRepository.existsById(userId);
    }
}
