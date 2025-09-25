package com.example.MOCKsProject.repository.eventlist;

import com.example.MOCKsProject.entity.eventlist.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.Optional;

public interface EventRepository extends JpaRepository<Event,Long> {
    @Query(value = "SELECT e.*, COUNT(b.event_id) AS booking_count " +
            "FROM events e " +
            "LEFT JOIN bookings b ON e.id = b.event_id " +
            "WHERE (:search IS NULL OR LOWER(e.title) LIKE LOWER(CONCAT('%', :search, '%'))) " +
            "GROUP BY e.id " +
            "ORDER BY booking_count DESC ",
            countQuery = "SELECT COUNT(DISTINCT e.id) " +
                    "FROM events e " +
                    "LEFT JOIN bookings b ON e.id = b.event_id " +
                    "WHERE LOWER(e.title) LIKE LOWER(CONCAT('%',:search,'%'))"
            ,nativeQuery = true)
    Page<Event> findEventsByWithPopular(@Param("search") String search, Pageable pageable);

    @Query(value = "SELECT e.* " +
            "FROM events e " +
            "WHERE e.date_time >= NOW() AND (:search IS NULL OR LOWER(e.title) LIKE LOWER(CONCAT('%', :search, '%'))) " +
            "ORDER BY e.date_time ASC ",
            countQuery = "SELECT COUNT(*) " +
                    "FROM events e " +
                    "WHERE e.date_time >= NOW() " +
                    "AND (:search IS NULL OR LOWER(e.title) LIKE LOWER(CONCAT('%', :search, '%'))) "
            , nativeQuery = true)
    Page<Event> findEventsByWithUpcoming(@Param("search") String search, Pageable pageable);

    @Query(value = "SELECT e.*, " +
            "(6371 * ACOS( " +
            "COS(RADIANS(:lat)) " +
            "* COS(RADIANS(e.latitude)) " +
            "* COS(RADIANS(e.longitude) - RADIANS(:lon)) " +
            "+ SIN(RADIANS(:lat)) " +
            "* SIN(RADIANS(e.latitude)) " +
            ")) AS distance " +
            "FROM events e " +
            "HAVING distance <= 50  AND (:search IS NULL OR LOWER(e.title) LIKE LOWER(CONCAT('%', :search, '%'))) " +
            "ORDER BY distance",
            countQuery = "SELECT e.*, " +
                    "(6371 * ACOS( " +
                    "COS(RADIANS(:lat)) " +
                    "* COS(RADIANS(e.latitude)) " +
                    "* COS(RADIANS(e.longitude) - RADIANS(:lon)) " +
                    "+ SIN(RADIANS(:lat)) " +
                    "* SIN(RADIANS(e.latitude)) " +
                    ")) AS distance " +
                    "FROM events e " +
                    "HAVING distance <= 50 " +
                    "ORDER BY distance"
            ,nativeQuery = true)
    Page<Event> findByWithNearby(@Param("search") String search, @Param("lat") BigDecimal lat, @Param("lon") BigDecimal lon, Pageable pageable);
}
