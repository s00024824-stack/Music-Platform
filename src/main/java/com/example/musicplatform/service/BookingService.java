package com.example.musicplatform.service;

import com.example.musicplatform.model.Booking;
import com.example.musicplatform.repository.BookingRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class BookingService {

    private final BookingRepository  bookingRepository;

    @Autowired
    public BookingService(BookingRepository bookingRepository) {

        this.bookingRepository = bookingRepository;
    }

    public List<Booking> getAll() {
        return bookingRepository.findAll();
    }
}
