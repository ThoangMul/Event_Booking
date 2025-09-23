package com.example.MOCKsProject.repository.eventlist;

import com.example.MOCKsProject.entity.eventlist.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface EventRepository extends JpaRepository<Event,Integer> {
    @Query("SELECT e FROM Event e " +
            "WHERE (:search IS NULL OR e.name LIKE %:search%) " +
            "AND e.dateTime > CURRENT_TIMESTAMP " +
            "ORDER BY e.dateTime ASC")
    Page<Event> findByWithUpcomming(@Param("search") String search, Pageable pageable);
}
