package com.example.musicplatform.controller;

import com.example.musicplatform.model.PlaylistTrack;
import com.example.musicplatform.service.PlaylistTrackService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/playlist-tracks")
public class PlaylistTrackController {

    private final PlaylistTrackService playlistTrackService;

    @Autowired
    public PlaylistTrackController(PlaylistTrackService playlistTrackService) {
        this.playlistTrackService = playlistTrackService;
    }

    @GetMapping
    public ResponseEntity<List<PlaylistTrack>> getAll() {
        return ResponseEntity.ok(playlistTrackService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PlaylistTrack> getById(@PathVariable Long id) {
        return ResponseEntity.ok(playlistTrackService.getById(id));
    }

    @PostMapping
    public ResponseEntity<PlaylistTrack> create(@Valid @RequestBody PlaylistTrack playlistTrack) {
        return ResponseEntity.status(HttpStatus.CREATED).body(playlistTrackService.create(playlistTrack));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        playlistTrackService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<PlaylistTrack> update(@PathVariable Long id, @Valid @RequestBody PlaylistTrack playlistTrack) {
        return ResponseEntity.ok(playlistTrackService.update(id, playlistTrack));
    }
}