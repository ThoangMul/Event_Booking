package com.example.MOCKsProject.dto.profile;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record ProfileRequest (
        @NotBlank(message = "Full name is required")
        String fullName,

        @URL(message = "Invalid avatar URL")
        String avatar
) {
}
