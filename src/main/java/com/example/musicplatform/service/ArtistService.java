package com.example.musicplatform.service;

import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Artist;
import com.example.musicplatform.repository.ArtistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ArtistService {

    private final ArtistRepository artistRepository;

    @Autowired
    public ArtistService(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    public List<Artist> getAll() {

        return artistRepository.findAll();
    }

    public Artist getById(Long id) {
        return artistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Artist not found with id " + id));
    }

    public Artist create(Artist artist) {
        artist.setRegisteredAt(LocalDate.now());
        return artistRepository.save(artist);
    }

    public void delete(Long id) {
        artistRepository.deleteById(id);
    }
    public Artist update(Long id, Artist updatedArtist) {
        Artist artist = getById(id);
        artist.setFirstName(updatedArtist.getFirstName());
        artist.setLastName(updatedArtist.getLastName());
        artist.setEmail(updatedArtist.getEmail());
        artist.setStageName(updatedArtist.getStageName());
        artist.setBio(updatedArtist.getBio());
        return artistRepository.save(artist);
    }
}
