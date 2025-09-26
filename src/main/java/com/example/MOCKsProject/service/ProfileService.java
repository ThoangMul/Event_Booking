package com.example.MOCKsProject.service;

import com.example.MOCKsProject.dto.profile.ProfileRequest;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.exception.ResourceNotFoundException;
import com.example.MOCKsProject.mapper.ProfileMapper;
import com.example.MOCKsProject.repository.UserRepository;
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
