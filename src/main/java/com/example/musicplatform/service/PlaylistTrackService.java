package com.example.musicplatform.service;

import com.example.musicplatform.exception.ForbiddenException;
import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Playlist;
import com.example.musicplatform.model.PlaylistTrack;
import com.example.musicplatform.repository.PlaylistRepository;
import com.example.musicplatform.repository.PlaylistTrackRepository;
import com.example.musicplatform.security.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PlaylistTrackService {

    private final PlaylistTrackRepository playlistTrackRepository;
    private final PlaylistRepository playlistRepository;
    private final SecurityUtils securityUtils;

    @Autowired
    public PlaylistTrackService(PlaylistTrackRepository playlistTrackRepository,
                                PlaylistRepository playlistRepository,
                                SecurityUtils securityUtils) {
        this.playlistTrackRepository = playlistTrackRepository;
        this.playlistRepository = playlistRepository;
        this.securityUtils = securityUtils;
    }

    public List<PlaylistTrack> getAll() {
        return playlistTrackRepository.findAll();
    }

    public PlaylistTrack getById(Long id) {
        return playlistTrackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("PlaylistTrack not found with id " + id));
    }

    public PlaylistTrack create(PlaylistTrack playlistTrack) {
        Playlist playlist = playlistRepository.findById(playlistTrack.getPlaylist().getId())
                .orElseThrow(() -> new ResourceNotFoundException("Playlist not found"));

        if (!securityUtils.isAdmin() && !playlist.getUser().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi aggiungere tracce a una playlist che non è tua");
        }

        playlistTrack.setPlaylist(playlist);
        playlistTrack.setAddedAt(LocalDateTime.now());
        return playlistTrackRepository.save(playlistTrack);
    }

    public void delete(Long id) {
        PlaylistTrack playlistTrack = getById(id);

        if (!securityUtils.isAdmin() && !playlistTrack.getPlaylist().getUser().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi rimuovere tracce da una playlist che non è tua");
        }

        playlistTrackRepository.delete(playlistTrack);
    }

    public PlaylistTrack update(Long id, PlaylistTrack updatedPlaylistTrack) {
        PlaylistTrack playlistTrack = getById(id);

        if (!securityUtils.isAdmin() && !playlistTrack.getPlaylist().getUser().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi modificare una traccia in una playlist che non è tua");
        }

        playlistTrack.setPosition(updatedPlaylistTrack.getPosition());
        playlistTrack.setPlaylist(updatedPlaylistTrack.getPlaylist());
        playlistTrack.setTrack(updatedPlaylistTrack.getTrack());
        return playlistTrackRepository.save(playlistTrack);
    }
}