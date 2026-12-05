package com.example.musicplatform.service;

import com.example.musicplatform.exception.ForbiddenException;
import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Playlist;
import com.example.musicplatform.repository.PlaylistRepository;
import com.example.musicplatform.security.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;
    private final SecurityUtils securityUtils;

    @Autowired
    public PlaylistService(PlaylistRepository playlistRepository, SecurityUtils securityUtils) {
        this.playlistRepository = playlistRepository;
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
        playlist.setName(updatedPlaylist.getName());
        playlist.setCoverImageUrl(updatedPlaylist.getCoverImageUrl());
        playlist.setUser(updatedPlaylist.getUser());
        return playlistRepository.save(playlist);
    }
}