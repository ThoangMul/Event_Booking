package com.example.MOCKsProject.controller;

import com.example.MOCKsProject.dto.profile.ProfileRequest;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.service.ProfileService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/users")
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService) {
        this.profileService = profileService;
    }

    @PutMapping(value = "/profile")
    public ResponseEntity<?> updateProfile(@Valid @RequestBody ProfileRequest profileRequest) {
        User userDetails = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email = userDetails.getUsername();

        Map<String, Object> response = new LinkedHashMap<>();

        response.put("success", true);
        response.put("message", "Profile updated successfully");
        response.put("data", profileService.updateProfile(email, profileRequest));

        return new ResponseEntity<>(response, HttpStatus.OK);
    }
}
