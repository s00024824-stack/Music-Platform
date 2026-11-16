package com.example.musicplatform.repository;
import com.example.musicplatform.model.Track;
import org.springframework.data.jpa.repository.JpaRepository;


public interface TrackRepository extends JpaRepository<Track, Long> {

}

