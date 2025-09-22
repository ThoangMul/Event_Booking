package com.example.MOCKsProject.repository.eventlist;

import com.example.MOCKsProject.entity.eventlist.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event,Integer> {
}
