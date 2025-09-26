package com.example.MOCKsProject.dto.profile;

public record ProfileResponse (
        Long userId,
        String fullName,
        String email,
        String avatar
) {
}
