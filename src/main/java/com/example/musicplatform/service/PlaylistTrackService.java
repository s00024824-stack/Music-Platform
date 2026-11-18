package com.example.musicplatform.service;



import com.example.musicplatform.model.PlaylistTrack;



import com.example.musicplatform.repository.PlaylistTrackRepository;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class PlaylistTrackService {

    private final PlaylistTrackRepository   playlistTrackRepository ;

    @Autowired
    public  PlaylistTrackService (PlaylistTrackRepository playlistTrackRepository) {
        this.playlistTrackRepository = playlistTrackRepository ;
    }

    public List<PlaylistTrack> getAll() { return  playlistTrackRepository.findAll();
    }
}