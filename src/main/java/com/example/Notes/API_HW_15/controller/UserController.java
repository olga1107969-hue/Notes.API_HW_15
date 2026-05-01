package com.example.Notes.API_HW_15.controller;

import com.example.Notes.API_HW_15.dto.UserUpdateDto;
import com.example.Notes.API_HW_15.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(Authentication authentication) {
        return ResponseEntity.ok(userService.findByUsername(authentication.getName()));
    }

    @PutMapping("/me")
    public ResponseEntity<?> updateProfile(@RequestBody UserUpdateDto dto, Authentication authentication) {
        return ResponseEntity.ok(userService.update(authentication.getName(), dto));
    }
}
