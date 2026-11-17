package com.example.musicplatform.service;
import com.example.musicplatform.model.Genre;
import com.example.musicplatform.repository.GenreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GenreService {

    private final GenreRepository  genreRepository;

    @Autowired
    public GenreService(GenreRepository genreRepository) {

        this.genreRepository = genreRepository;
    }

    public List<Genre> getAll() {
        return genreRepository.findAll();
    }
}