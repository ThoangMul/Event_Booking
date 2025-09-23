package com.example.MOCKsProject.mapper;

import com.example.MOCKsProject.dto.reminder.ReminderRequest;
import com.example.MOCKsProject.dto.reminder.ReminderResponse;
import com.example.MOCKsProject.entity.reminder.Reminder;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReminderMapper {

    //entity -> response
    @Mapping(source = "eventReminder", target = "eventReminder")
    ReminderResponse toResponse(Reminder reminder);

    //request -> entity
    @Mapping(source = "eventReminder", target = "eventReminder")
    Reminder toEntity(ReminderRequest request);
}
