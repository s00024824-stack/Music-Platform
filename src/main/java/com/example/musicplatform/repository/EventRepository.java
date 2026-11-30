package com.example.musicplatform.repository;

import com.example.musicplatform.model.Artist;
import com.example.musicplatform.model.Event;
import com.example.musicplatform.model.Genre;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;


public interface EventRepository extends JpaRepository<Event, Long> {
    List<Event> findByArtist(Artist artist);
    @Query("SELECT e FROM Event e JOIN e.artist.genres g WHERE g = :genre")
    List<Event> findEventsByGenre(@Param("genre") Genre genre);

}

