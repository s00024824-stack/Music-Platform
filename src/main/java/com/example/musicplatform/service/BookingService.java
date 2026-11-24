package com.example.musicplatform.service;

import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Booking;
import com.example.musicplatform.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;

    @Autowired
    public BookingService(BookingRepository bookingRepository) {
        this.bookingRepository = bookingRepository;
    }

    public List<Booking> getAll() {
        return bookingRepository.findAll();
    }

    public Booking getById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id " + id));
    }

    public Booking create(Booking booking) {
        booking.setBookingDate(LocalDateTime.now());
        return bookingRepository.save(booking);
    }

    public void delete(Long id) {
        bookingRepository.deleteById(id);
    }

    public Booking update(Long id, Booking updatedBooking) {
        Booking booking = getById(id);
        booking.setStatus(updatedBooking.getStatus());
        booking.setUser(updatedBooking.getUser());
        booking.setEvent(updatedBooking.getEvent());
        return bookingRepository.save(booking);
    }
}