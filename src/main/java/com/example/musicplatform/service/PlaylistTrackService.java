package com.example.musicplatform.service;

import com.example.musicplatform.model.PlaylistTrack;
import com.example.musicplatform.repository.PlaylistTrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlaylistTrackService {

    private final PlaylistTrackRepository playlistTrackRepository;

    @Autowired
    public PlaylistTrackService(PlaylistTrackRepository playlistTrackRepository) {
        this.playlistTrackRepository = playlistTrackRepository;
    }

    public List<PlaylistTrack> getAll() {
        return playlistTrackRepository.findAll();
    }

    public PlaylistTrack getById(Long id) {
        return playlistTrackRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("PlaylistTrack not found with id " + id));
    }

    public PlaylistTrack create(PlaylistTrack playlistTrack) {
        return playlistTrackRepository.save(playlistTrack);
    }

    public void delete(Long id) {
        playlistTrackRepository.deleteById(id);
    }

    public PlaylistTrack update(Long id, PlaylistTrack updatedPlaylistTrack) {
        PlaylistTrack playlistTrack = getById(id);
        playlistTrack.setAddedAt(updatedPlaylistTrack.getAddedAt());
        playlistTrack.setPosition(updatedPlaylistTrack.getPosition());
        playlistTrack.setPlaylist(updatedPlaylistTrack.getPlaylist());
        playlistTrack.setTrack(updatedPlaylistTrack.getTrack());
        return playlistTrackRepository.save(playlistTrack);
    }
}