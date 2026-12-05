package com.example.musicplatform.controller;

import com.example.musicplatform.dto.ArtistStatsDTO;
import com.example.musicplatform.model.Event;
import com.example.musicplatform.service.EventService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    private final EventService eventService;

    @Autowired
    public EventController(EventService eventService) {
        this.eventService = eventService;
    }

    @GetMapping
    public ResponseEntity<List<Event>> getAll() {
        return ResponseEntity.ok(eventService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Event> getById(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.getById(id));
    }

    @GetMapping("/sorted")
    public ResponseEntity<List<Event>> getSortedByDate(@RequestParam(defaultValue = "asc") String direction) {
        return ResponseEntity.ok(eventService.getAllSortedByDate(direction));
    }

    @GetMapping("/stats/artist/{artistId}")
    public ResponseEntity<ArtistStatsDTO> getArtistStats(@PathVariable Long artistId) {
        return ResponseEntity.ok(eventService.getArtistStats(artistId));
    }

    @PostMapping
    public ResponseEntity<Event> create(@Valid @RequestBody Event event) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventService.create(event));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        eventService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Event> update(@PathVariable Long id, @Valid @RequestBody Event event) {
        return ResponseEntity.ok(eventService.update(id, event));
    }
}