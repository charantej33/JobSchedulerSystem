package com.jobscheduler.service;

import org.springframework.stereotype.Service;

import com.jobscheduler.entity.User;
import com.jobscheduler.entity.dto.UserRegisterationDto;
import com.jobscheduler.entity.dto.UserResponseDto;
import com.jobscheduler.entity.enums.UserRole;
import com.jobscheduler.repositary.UserRepositary;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
private final UserRepositary userRepository;

    @Transactional
    public UserResponseDto createUser(UserRegisterationDto request) {
        if (userRepository.existsByUsername(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }
        
        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists");
        }
          User user = User.builder()
                .username(request.getUsername())
                .password(request.getPassword()) // TODO: Encrypt password in security phase
                .role(request.getRole().name())
                .isActive(true)
                .build();
        
        // Save user
        User savedUser = userRepository.save(user);
        
        // Convert to response
        return mapToResponse(savedUser);
    }

    private UserResponseDto mapToResponse(User user) {
         return UserResponseDto.builder()
                .id(user.getUserId())
                .username(user.getUsername())
                .role(UserRole.valueOf(user.getRole()))
                .isActive(user.isActive())
                .createdAt(user.getCreatedat())
                .updatedAt(user.getUpdatedat())
                .build();
    }

   public UserResponseDto getUserById(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id: " + id));
        return mapToResponse(user);
    }
    
    public UserResponseDto getUserByUsername(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found with username: " + username));
        return mapToResponse(user);
    }

    
}
