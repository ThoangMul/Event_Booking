package com.example.MOCKsProject.service;

import com.example.MOCKsProject.dto.reminder.ReminderRequest;
import com.example.MOCKsProject.dto.reminder.ReminderResponse;
import com.example.MOCKsProject.entity.reminder.Reminder;
import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.exception.NotFoundException;
import com.example.MOCKsProject.mapper.ReminderMapper;
import com.example.MOCKsProject.repository.ReminderRepository;
import com.example.MOCKsProject.repository.UserRepository;
import org.springframework.stereotype.Service;

@Service
public class ReminderService {

    private final ReminderRepository reminderRepository;
    private final UserRepository userRepository;
    private final ReminderMapper reminderMapper;

    public ReminderService(ReminderRepository reminderRepository, UserRepository userRepository, ReminderMapper reminderMapper) {
        this.reminderRepository = reminderRepository;
        this.userRepository = userRepository;
        this.reminderMapper = reminderMapper;
    }

    public ReminderResponse updateReminder(ReminderRequest request) {
        //Fake userId
        Long userId = 1L;

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new NotFoundException("User not found"));

        Reminder reminder = reminderRepository.findByUserId(userId)
                .orElse(new Reminder());

        reminder.setUser(user);
        reminder.setEventReminder(request.getEventReminder());

        Reminder saved = reminderRepository.save(reminder);

        return reminderMapper.toResponse(saved);
    }
}
