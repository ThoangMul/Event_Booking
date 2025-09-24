package com.example.MOCKsProject.service.profile;

import com.example.MOCKsProject.dto.loginregister.AuthResponse;
import com.example.MOCKsProject.dto.profile.ProfileRequest;
import com.example.MOCKsProject.dto.profile.ProfileResponse;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.exception.loginregister.ResourceNotFoundException;
import com.example.MOCKsProject.mapper.ProfileMapper;
import com.example.MOCKsProject.repository.UserRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

@Service
public class ProfileService {
    private final UserRepository userRepository;

    public ProfileService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Object updateProfile(String email, ProfileRequest profileRequest) {
        var u = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));

        u.setFullName(profileRequest.fullName());
        u.setAvatar(profileRequest.avatar());

        User userSaved = userRepository.save(u);

        return ProfileMapper.toDTO(userSaved);
    }
}
