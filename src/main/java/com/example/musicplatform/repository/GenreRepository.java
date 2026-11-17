package com.example.musicplatform.repository;
import com.example.musicplatform.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;


public interface GenreRepository extends JpaRepository<Genre, Long> {

}

