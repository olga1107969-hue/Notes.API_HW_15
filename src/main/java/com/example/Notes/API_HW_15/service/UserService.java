package com.example.Notes.API_HW_15.service;

import com.example.Notes.API_HW_15.entity.User;
import com.example.Notes.API_HW_15.repository.UserRepository;
import com.example.Notes.API_HW_15.dto.UserUpdateDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public User findByUsername(String username) {
        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    public User update(String username, UserUpdateDto dto) {
        User user = findByUsername(username);
        if (dto.getUsername() != null) user.setUsername(dto.getUsername());
        if (dto.getEmail() != null) user.setEmail(dto.getEmail());
        return userRepository.save(user);
    }
}