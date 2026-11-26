package com.example.musicplatform.controller;

import com.example.musicplatform.model.Playlist;
import com.example.musicplatform.service.PlaylistService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/playlists")
public class PlaylistController {

    private final PlaylistService playlistService;

    @Autowired
    public PlaylistController(PlaylistService playlistService) {
        this.playlistService = playlistService;
    }

    @GetMapping
    public ResponseEntity<List<Playlist>> getAll() {
        return ResponseEntity.ok(playlistService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Playlist> getById(@PathVariable Long id) {
        return ResponseEntity.ok(playlistService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Playlist> create(@Valid @RequestBody Playlist playlist) {
        return ResponseEntity.status(HttpStatus.CREATED).body(playlistService.create(playlist));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        playlistService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<Playlist> update(@PathVariable Long id, @Valid @RequestBody Playlist playlist) {
        return ResponseEntity.ok(playlistService.update(id, playlist));
    }
}