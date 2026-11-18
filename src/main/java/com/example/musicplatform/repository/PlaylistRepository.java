package com.example.musicplatform.repository;

import com.example.musicplatform.model.Playlist;
import org.springframework.data.jpa.repository.JpaRepository;


public interface PlaylistRepository extends JpaRepository<Playlist, Long> {

}

