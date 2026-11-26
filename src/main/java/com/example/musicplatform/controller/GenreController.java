package com.example.musicplatform.controller;

import com.example.musicplatform.model.Genre;
import com.example.musicplatform.service.GenreService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/genres")
public class GenreController {
    private final GenreService genreService;

    @Autowired
    public GenreController(GenreService genreService){
        this.genreService = genreService;
    }

    @GetMapping
    public ResponseEntity<List<Genre>> getAll() {
        return ResponseEntity.ok(genreService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Genre> getById(@PathVariable Long id){
        return ResponseEntity.ok(genreService.getById(id));

    }
    @PostMapping
    public ResponseEntity<Genre> create(@Valid  @RequestBody Genre genre){
        return ResponseEntity.status(HttpStatus.CREATED).body(genreService.create(genre));

    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id ) {
        genreService.delete(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();

    }
    @PutMapping("/{id}")
    public ResponseEntity<Genre> update (@PathVariable Long id, @Valid @RequestBody Genre genre) {
        return ResponseEntity.ok(genreService.update(id, genre));
    }
}
