package com.example.MOCKsProject.reminder;

import com.example.MOCKsProject.dto.reminder.ReminderRequest;
import com.example.MOCKsProject.dto.reminder.ReminderResponse;

import com.example.MOCKsProject.entity.User;
import com.example.MOCKsProject.entity.reminder.Reminder;
import com.example.MOCKsProject.mapper.ReminderMapper;
import com.example.MOCKsProject.repository.ReminderRepository;
import com.example.MOCKsProject.repository.UserRepository;
import com.example.MOCKsProject.service.ReminderService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ReminderServiceTest {

    @Mock
    private ReminderRepository reminderRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private ReminderMapper reminderMapper;

    @InjectMocks
    private ReminderService reminderService;

    private User user;
    private Reminder reminder;
    private ReminderRequest request;
    private ReminderResponse response;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        user = new User();
        user.setId(1L);
        user.setEmail("user@example.com");

        reminder = new Reminder();
        reminder.setId(10L);
        reminder.setUser(user);
        reminder.setEventReminder(true);

        request = new ReminderRequest(true);

        response = new ReminderResponse(true);
    }

    @Test
    @DisplayName("Update reminder when it already exists")
    void testUpdateReminder_UpdateExisting() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(reminderRepository.findByUserId(1L)).thenReturn(Optional.of(reminder));
        when(reminderRepository.save(reminder)).thenReturn(reminder);
        when(reminderMapper.toResponse(reminder)).thenReturn(response);

        // Act
        ReminderResponse result = reminderService.updateReminder(1L, request);

        // Assert
        assertNotNull(result);
        assertTrue(result.getEventReminder());

        //verify
        verify(reminderRepository, times(1)).save(reminder);
    }

    @Test
    @DisplayName("Create a new reminder when the user does not have a reminder yet")
    void testUpdateReminder_CreateNew() {
        // Arrange
        when(userRepository.findById(1L)).thenReturn(Optional.of(user));
        when(reminderRepository.findByUserId(1L)).thenReturn(Optional.empty());
        when(reminderRepository.save(any(Reminder.class))).thenReturn(reminder);
        when(reminderMapper.toResponse(reminder)).thenReturn(response);

        // Act
        ReminderResponse result = reminderService.updateReminder(1L, request);

        // Assert
        assertNotNull(result);
        assertTrue(result.getEventReminder());

        //verify
        verify(reminderRepository, times(1)).save(any(Reminder.class));
    }

    @Test
    @DisplayName("Throw RuntimeException when user does not exist")
    void testUpdateReminder_UserNotFound() {
        // Arrange
        when(userRepository.findById(99L)).thenReturn(Optional.empty());

        // Assert
        assertThrows(RuntimeException.class, () -> reminderService.updateReminder(99L, request));

        //verify
        verify(reminderRepository, never()).save(any());
    }
}
