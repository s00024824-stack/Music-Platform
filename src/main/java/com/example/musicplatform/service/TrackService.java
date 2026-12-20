package com.example.musicplatform.service;

import com.example.musicplatform.exception.ForbiddenException;
import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Track;
import com.example.musicplatform.repository.TrackRepository;
import com.example.musicplatform.security.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TrackService {

    private final TrackRepository trackRepository;
    private final SecurityUtils securityUtils;

    @Autowired
    public TrackService(TrackRepository trackRepository, SecurityUtils securityUtils) {
        this.trackRepository = trackRepository;
        this.securityUtils = securityUtils;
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
        Track track = trackRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Track not found with id " + id));

        if (!securityUtils.isAdmin() && !track.getAlbum().getArtist().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi cancellare una track che non ti appartiene");
        }

        trackRepository.delete(track);
    }

    public Track update(Long id, Track updatedTrack) {
        Track track = getById(id);

        if (!securityUtils.isAdmin() && !track.getAlbum().getArtist().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi modificare una track che non ti appartiene");
        }

        track.setTitle(updatedTrack.getTitle());
        track.setDurationSeconds(updatedTrack.getDurationSeconds());
        track.setAudioUrl(updatedTrack.getAudioUrl());
        track.setReleaseDate(updatedTrack.getReleaseDate());
        track.setAlbum(updatedTrack.getAlbum());
        return trackRepository.save(track);
    }
}