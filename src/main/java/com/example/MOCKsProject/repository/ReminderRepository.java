package com.example.MOCKsProject.repository;

import com.example.MOCKsProject.entity.reminder.Reminder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ReminderRepository extends JpaRepository<Reminder, Long> {
    Optional<Reminder> findByUserId(Long userId);
}
