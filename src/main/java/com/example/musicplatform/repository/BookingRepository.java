package com.example.musicplatform.repository;

import com.example.musicplatform.model.Booking;
import com.example.musicplatform.model.User;
import com.example.musicplatform.model.enums.BookingStatus;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookingRepository extends JpaRepository<Booking, Long> {
    List<Booking> findByStatus(BookingStatus status);
    List<Booking> findByStatusAndUser(BookingStatus status, User user );
}











