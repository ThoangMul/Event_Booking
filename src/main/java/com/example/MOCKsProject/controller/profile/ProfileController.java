package com.example.MOCKsProject.controller.profile;

import com.example.MOCKsProject.dto.profile.ProfileRequest;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.service.loginregister.AuthService;
import com.example.MOCKsProject.service.profile.ProfileService;
import jakarta.validation.Valid;
import org.springframework.context.annotation.Profile;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping(value = "/api/users")
public class ProfileController {
    private final ProfileService profileService;

    public ProfileController(ProfileService profileService, AuthService authService) {
        this.profileService = profileService;
    }

    @PutMapping(value = "/profile")
    public ResponseEntity<?> updateProfile(@Valid @RequestBody ProfileRequest profileRequest) {
        User userDetails = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        String email = userDetails.getUsername();

        return new ResponseEntity<>(Map.of(
                "success", true,
                "message", "Profile updated successfully",
                "data", profileService.updateProfile(email, profileRequest)
        ), HttpStatus.OK);
    }
}
