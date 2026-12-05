package com.example.musicplatform.controller;

import com.example.musicplatform.dto.UpdateProfileImageDTO;
import com.example.musicplatform.model.User;
import com.example.musicplatform.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PatchMapping("/me/profile-image")
    public ResponseEntity<User> updateProfileImage(@Valid @RequestBody UpdateProfileImageDTO request) {
        return ResponseEntity.ok(userService.updateProfileImage(request.getProfileImageUrl()));
    }
}