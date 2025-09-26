package com.example.MOCKsProject.mapper;

import com.example.MOCKsProject.dto.profile.ProfileRequest;
import com.example.MOCKsProject.dto.profile.ProfileResponse;
import com.example.MOCKsProject.entity.User;


public class ProfileMapper {
    public static ProfileResponse toDTO(User user) {
        return new ProfileResponse(user.getId(), user.getFullName(), user.getEmail(), user.getAvatar());
    }

    public static User toEntity(ProfileRequest req) {
        User user = new User();

        user.setFullName(req.fullName());
        user.setAvatar(req.avatar());

        return user;
    }
}
