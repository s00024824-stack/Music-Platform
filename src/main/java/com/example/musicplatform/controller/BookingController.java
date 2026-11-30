package com.example.musicplatform.controller;

import com.example.musicplatform.model.Booking;
import com.example.musicplatform.service.BookingService;
import com.example.musicplatform.service.StripeService;
import com.stripe.exception.StripeException;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final BookingService bookingService;
    private final StripeService stripeService;

    @Autowired
    public BookingController(BookingService bookingService, StripeService stripeService) {
        this.bookingService = bookingService;
        this.stripeService = stripeService;
    }

    @GetMapping
    public ResponseEntity<List<Booking>> getAll() {
        return ResponseEntity.ok(bookingService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Booking> getById(@PathVariable Long id) {
        return ResponseEntity.ok(bookingService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Booking> create(@Valid @RequestBody Booking booking) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.create(booking));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        bookingService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Booking> update(@PathVariable Long id, @Valid @RequestBody Booking booking) {
        return ResponseEntity.ok(bookingService.update(id, booking));
    }

    @GetMapping("/{id}/checkout")
    public ResponseEntity<String> checkout(@PathVariable Long id) {
        Booking booking = bookingService.getById(id);
        String eventName = booking.getEvent().getName();
        long priceInCents = Math.round(booking.getEvent().getPrice() * 100);

        try {
            String checkoutUrl = stripeService.createCheckoutSession(eventName, priceInCents);
            return ResponseEntity.ok(checkoutUrl);
        } catch (StripeException e) {
            throw new RuntimeException("Errore nella creazione della sessione di pagamento Stripe", e);
        }
    }
}
