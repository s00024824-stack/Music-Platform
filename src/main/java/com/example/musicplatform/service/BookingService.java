package com.example.musicplatform.service;

import com.example.musicplatform.exception.ForbiddenException;
import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Booking;
import com.example.musicplatform.model.User;
import com.example.musicplatform.repository.BookingRepository;
import com.example.musicplatform.repository.UserRepository;
import com.example.musicplatform.security.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository bookingRepository;
    private final UserRepository userRepository;
    private final SecurityUtils securityUtils;

    @Autowired
    public BookingService(BookingRepository bookingRepository, UserRepository userRepository, SecurityUtils securityUtils) {
        this.bookingRepository = bookingRepository;
        this.userRepository = userRepository;
        this.securityUtils = securityUtils;
    }

    public List<Booking> getAll() {
        return bookingRepository.findAll();
    }

    public Booking getById(Long id) {
        return bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id " + id));
    }

    public Booking create(Booking booking) {
        User currentUser = userRepository.findByEmail(securityUtils.getCurrentUserEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Utente non trovato"));
        booking.setUser(currentUser);
        booking.setBookingDate(LocalDateTime.now());
        return bookingRepository.save(booking);
    }

    public void delete(Long id) {
        Booking booking = bookingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Booking not found with id " + id));

        if (!securityUtils.isAdmin() && !booking.getUser().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi cancellare una prenotazione che non ti appartiene");
        }

        bookingRepository.delete(booking);
    }

    public Booking update(Long id, Booking updatedBooking) {
        Booking booking = getById(id);

        if (!securityUtils.isAdmin() && !booking.getUser().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi modificare una prenotazione che non ti appartiene");
        }

        booking.setStatus(updatedBooking.getStatus());
        return bookingRepository.save(booking);
    }
}