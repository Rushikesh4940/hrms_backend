package com.rsr.hrms.service;

import com.rsr.hrms.dto.LoginRequest;
import com.rsr.hrms.dto.UserDTO;
import com.rsr.hrms.model.User;
import com.rsr.hrms.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional(readOnly = true)
    public UserDTO login(LoginRequest request) {
        User user = userRepository.findByUsername(request.username())
                .orElseThrow(() -> new RuntimeException("Invalid username or password"));

        // Simple password check (In production, use BCrypt)
        if (!user.getPassword().equals(request.password())) {
            throw new RuntimeException("Invalid username or password");
        }

        return mapToDTO(user);
    }

    @Transactional
    public UserDTO register(User user) {
        // Basic validation
        if (userRepository.findByUsername(user.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }
        User savedUser = userRepository.save(user);
        return mapToDTO(savedUser);
    }

    private UserDTO mapToDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getUsername(),
                user.getRole(),
                user.getEmployeeId());
    }
}
