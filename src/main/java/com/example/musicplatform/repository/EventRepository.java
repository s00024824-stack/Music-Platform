package com.example.musicplatform.repository;

import com.example.musicplatform.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;


public interface EventRepository extends JpaRepository<Event, Long> {

}

