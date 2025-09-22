package com.example.MOCKsProject.repository.eventmanagement;

import com.example.MOCKsProject.entity.eventmanagement.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event,Integer> {
}
