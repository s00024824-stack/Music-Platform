package com.example.musicplatform.service;

import com.example.musicplatform.model.Playlist;
import com.example.musicplatform.repository.PlaylistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlaylistService {

    private final PlaylistRepository playlistRepository;

    @Autowired
    public PlaylistService(PlaylistRepository playlistRepository) {
        this.playlistRepository = playlistRepository;
    }

    public List<Playlist> getAll() {
        return playlistRepository.findAll();
    }

    public Playlist getById(Long id) {
        return playlistRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Playlist not found with id " + id));
    }

    public Playlist create(Playlist playlist) {
        return playlistRepository.save(playlist);
    }

    public void delete(Long id) {
        playlistRepository.deleteById(id);
    }

    public Playlist update(Long id, Playlist updatedPlaylist) {
        Playlist playlist = getById(id);
        playlist.setName(updatedPlaylist.getName());
        playlist.setCoverImageUrl(updatedPlaylist.getCoverImageUrl());
        playlist.setCreatedAt(updatedPlaylist.getCreatedAt());
        playlist.setUser(updatedPlaylist.getUser());
        return playlistRepository.save(playlist);
    }
}