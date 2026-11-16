package com.example.musicplatform.repository;

import com.example.musicplatform.model.Album;
import org.springframework.data.jpa.repository.JpaRepository;


public interface AlbumRepository extends JpaRepository<Album, Long> {

}

