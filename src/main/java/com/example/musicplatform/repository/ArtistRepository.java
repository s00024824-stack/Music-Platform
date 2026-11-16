package com.example.musicplatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.musicplatform.model.Artist;

public interface ArtistRepository extends JpaRepository<Artist, Long> {

}
