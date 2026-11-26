package com.example.musicplatform.controller;

import com.example.musicplatform.model.Track;
import com.example.musicplatform.service.TrackService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tracks")
public class TrackController {
    private final TrackService trackService;

    @Autowired
    public TrackController (TrackService trackService ) {
        this.trackService = trackService;
    }
    @GetMapping
    public ResponseEntity<List<Track>> getAll() {
        return ResponseEntity.ok(trackService.getAll());
    }
    @GetMapping("/{id}")
    public ResponseEntity<Track> getById(@PathVariable Long id) {
        return ResponseEntity.ok(trackService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Track> create(@Valid @RequestBody Track track) {
        return ResponseEntity.status(HttpStatus.CREATED). body(trackService.create(track));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id){
        trackService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
    @PutMapping("/{id}")
    public ResponseEntity<Track> update ( @PathVariable Long id, @Valid @RequestBody Track track ){
        return ResponseEntity.ok(trackService.update(id, track));
    }

}

