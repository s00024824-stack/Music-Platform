package com.example.musicplatform.service;

import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Track;
import com.example.musicplatform.repository.TrackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TrackService {

    private final TrackRepository trackRepository;

    @Autowired
    public TrackService(TrackRepository trackRepository) {
        this.trackRepository = trackRepository;
    }

    public List<Track> getAll() {
        return trackRepository.findAll();
    }

    public Track getById(Long id) {
        return trackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Track not found with id " + id));
    }

    public Track create(Track track) {
        return trackRepository.save(track);
    }

    public void delete(Long id) {
        trackRepository.deleteById(id);
    }

    public Track update(Long id, Track updatedTrack) {
        Track track = getById(id);
        track.setTitle(updatedTrack.getTitle());
        track.setDurationSeconds(updatedTrack.getDurationSeconds());
        track.setAudioUrl(updatedTrack.getAudioUrl());
        track.setReleaseDate(updatedTrack.getReleaseDate());
        track.setAlbum(updatedTrack.getAlbum());
        return trackRepository.save(track);
    }
}