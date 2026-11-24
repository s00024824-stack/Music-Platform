package com.example.musicplatform.controller;

import com.example.musicplatform.model.Artist;
import com.example.musicplatform.model.Track;
import com.example.musicplatform.service.ArtistService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("/artists")
public class ArtistController {
    private final ArtistService artistService;

    @Autowired
    public ArtistController(ArtistService artistService) {
        this.artistService = artistService;

    }
    @GetMapping
    public ResponseEntity<List<Artist>> getAll() {
        return ResponseEntity.ok(artistService.getAll());
    }


    @GetMapping("/{id}")
    public ResponseEntity<Artist> getById(@PathVariable Long id) {
        return ResponseEntity.ok(artistService.getById(id));
    }

    @PostMapping
    public ResponseEntity<Artist> create(@Valid @RequestBody Artist artist) {
        return ResponseEntity.status(HttpStatus.CREATED).body(artistService.create(artist));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        artistService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }
    @PutMapping("/{id}")
    public ResponseEntity<Artist> update( @PathVariable Long id, @Valid @RequestBody Artist artist) {
        return ResponseEntity.ok(artistService.update(id, artist));
    }
}
