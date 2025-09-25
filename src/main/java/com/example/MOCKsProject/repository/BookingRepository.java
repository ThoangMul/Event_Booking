package com.example.MOCKsProject.repository;


import com.example.MOCKsProject.entity.booking.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Integer> {
    //find Booking by User
    List<Booking> findByUserId(Long userId);

    //find Booking by Event
    List<Booking> findByEventId(Long eventId);
}
