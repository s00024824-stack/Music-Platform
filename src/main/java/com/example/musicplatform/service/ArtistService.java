package com.example.musicplatform.service;

import com.example.musicplatform.exception.ForbiddenException;
import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Artist;
import com.example.musicplatform.model.enums.Role;
import com.example.musicplatform.repository.ArtistRepository;
import com.example.musicplatform.security.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ArtistService {

    private final ArtistRepository artistRepository;
    private final PasswordEncoder passwordEncoder;
    private final SecurityUtils securityUtils;

    @Autowired
    public ArtistService(ArtistRepository artistRepository, PasswordEncoder passwordEncoder, SecurityUtils securityUtils) {
        this.artistRepository = artistRepository;
        this.passwordEncoder = passwordEncoder;
        this.securityUtils = securityUtils;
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
        artist.setPassword(passwordEncoder.encode(artist.getPassword()));
        if (artist.getRole() == null) {
            artist.setRole(Role.ARTIST);
        }
        return artistRepository.save(artist);
    }

    public void delete(Long id) {
        Artist artist = getById(id);
        if (!securityUtils.isAdmin() && !artist.getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi cancellare un profilo artista che non è il tuo");
        }
        artistRepository.delete(artist);
    }

    public Artist update(Long id, Artist updatedArtist) {
        Artist artist = getById(id);

        if (!securityUtils.isAdmin() && !artist.getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi modificare un profilo artista che non è il tuo");
        }

        artist.setFirstName(updatedArtist.getFirstName());
        artist.setLastName(updatedArtist.getLastName());
        artist.setEmail(updatedArtist.getEmail());
        artist.setStageName(updatedArtist.getStageName());
        artist.setBio(updatedArtist.getBio());
        return artistRepository.save(artist);
    }
}