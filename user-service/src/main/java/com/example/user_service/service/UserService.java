package com.example.user_service.service;

import com.example.user_service.dto.UserDto;
import com.example.user_service.mapper.UserMapper;
import com.example.user_service.model.User;
import com.example.user_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    public UserDto createUser(UserDto request) {
        // Simulate user creation logic

        final User user = User.builder()
                .name(request.getName())
                .surname(request.getSurname())
                .email(request.getEmail())
                .address(request.getAddress())
                .alerting(request.isAlerting())
                .energyAlertingThreshold(request.getEnergyAlertingThreshold())
                .build();

        final User created = userRepository.save(user);
        return userMapper.toDto(created);
    }

    public UserDto getUserById(Long id) {
        return userRepository.findById(id).map(userMapper::toDto).orElse(null);
    }

    public void updateUser(Long id, UserDto request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User with id " + id + " not found"));

        user.setName(request.getName());
        user.setSurname(request.getSurname());
        user.setEmail(request.getEmail());
        user.setAddress(request.getAddress());
        user.setAlerting(request.isAlerting());
        user.setEnergyAlertingThreshold(request.getEnergyAlertingThreshold());

        userRepository.save(user);
    }

    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("User with id " + id + " not found"));

        userRepository.delete(user);
    }

}
