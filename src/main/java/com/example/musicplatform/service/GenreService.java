package com.example.musicplatform.service;
import com.example.musicplatform.exception.ForbiddenException;
import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Genre;
import com.example.musicplatform.repository.GenreRepository;
import com.example.musicplatform.security.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class GenreService {

    private final GenreRepository genreRepository;
    private final SecurityUtils securityUtils;

    @Autowired
    public GenreService(GenreRepository genreRepository, SecurityUtils securityUtils) {
        this.genreRepository = genreRepository;
        this.securityUtils = securityUtils;
    }

    public List<Genre> getAll() {
        return genreRepository.findAll();
    }

    public Genre getById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id " + id));
    }

    public Genre create(Genre genre) {
        if (securityUtils.isFan()) {
            throw new ForbiddenException("I fan non possono creare generi");
        }
        return genreRepository.save(genre);
    }

    public void delete(Long id) {
        if (securityUtils.isFan()) {
            throw new ForbiddenException("I fan non possono cancellare generi");
        }
        genreRepository.deleteById(id);
    }

    public Genre update(Long id, Genre updatedGenre) {
        if (securityUtils.isFan()) {
            throw new ForbiddenException("I fan non possono modificare generi");
        }
        Genre genre = getById(id);
        genre.setName(updatedGenre.getName());
        genre.setDescription(updatedGenre.getDescription());
        return genreRepository.save(genre);
    }
}