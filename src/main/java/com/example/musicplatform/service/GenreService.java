package com.example.musicplatform.service;
import com.example.musicplatform.exception.ResourceNotFoundException;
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
    public Genre getById(Long id) {
        return genreRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Genre not found with id " + id));
    }
    public Genre create(Genre genre){
        return genreRepository.save(genre);
    }
    public void delete(Long id) {
        genreRepository.deleteById(id);

    }
    public Genre update(Long id , Genre updatedGenre ) {
        Genre genre = getById(id);
        genre.setName(updatedGenre.getName());
        genre.setDescription(updatedGenre.getDescription());
        return genreRepository.save(genre);

    }

}
