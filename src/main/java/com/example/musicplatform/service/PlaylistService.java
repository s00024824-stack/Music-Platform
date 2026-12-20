package com.example.musicplatform.service;

import com.example.musicplatform.exception.ForbiddenException;
import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Playlist;
import com.example.musicplatform.model.User;
import com.example.musicplatform.repository.PlaylistRepository;
import com.example.musicplatform.repository.UserRepository;
import com.example.musicplatform.security.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final UserRepository userRepository;
    private final SecurityUtils securityUtils;

    @Autowired
    public PlaylistService(PlaylistRepository playlistRepository, UserRepository userRepository, SecurityUtils securityUtils) {
        this.playlistRepository = playlistRepository;
        this.userRepository = userRepository;
        this.securityUtils = securityUtils;
    }

    public List<Playlist> getAll() {
        return playlistRepository.findAll();
    }

    public Playlist getById(Long id) {
        return playlistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Playlist not found with id " + id));
    }

    public Playlist create(Playlist playlist) {
        if (!securityUtils.isFan()) {
            throw new ForbiddenException("Solo i fan possono creare playlist");
        }
        User currentUser = userRepository.findByEmail(securityUtils.getCurrentUserEmail())
                .orElseThrow(() -> new ResourceNotFoundException("Utente non trovato"));
        playlist.setUser(currentUser);
        playlist.setCreatedAt(LocalDateTime.now());
        return playlistRepository.save(playlist);
    }

    public void delete(Long id) {
        Playlist playlist = playlistRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Playlist not found with id " + id));

        if (!securityUtils.isAdmin() && !playlist.getUser().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi cancellare una playlist che non ti appartiene");
        }

        playlistRepository.delete(playlist);
    }

    public Playlist update(Long id, Playlist updatedPlaylist) {
        Playlist playlist = getById(id);

        if (!securityUtils.isAdmin() && !playlist.getUser().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi modificare una playlist che non ti appartiene");
        }

        playlist.setName(updatedPlaylist.getName());
        playlist.setCoverImageUrl(updatedPlaylist.getCoverImageUrl());
        return playlistRepository.save(playlist);
    }
}