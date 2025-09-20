package com.example.MOCKsProject.repository;

import com.example.MOCKsProject.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
