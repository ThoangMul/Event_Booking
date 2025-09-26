package com.example.MOCKsProject.dto.reminder;

import jakarta.validation.constraints.NotNull;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor
public class ReminderRequest {
    @NotNull(message = "Must be true or false")
    private Boolean eventReminder;
}
