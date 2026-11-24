package com.example.musicplatform.service;

import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Event;
import com.example.musicplatform.repository.EventRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;

    @Autowired
    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAll() {
        return eventRepository.findAll();
    }

    public Event getById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id " + id));
    }

    public Event create(Event event) {
        return eventRepository.save(event);
    }

    public void delete(Long id) {
        eventRepository.deleteById(id);
    }

    public Event update(Long id, Event updatedEvent) {
        Event event = getById(id);
        event.setName(updatedEvent.getName());
        event.setEventDate(updatedEvent.getEventDate());
        event.setLocation(updatedEvent.getLocation());
        event.setCapacity(updatedEvent.getCapacity());
        event.setPrice(updatedEvent.getPrice());
        event.setArtist(updatedEvent.getArtist());
        return eventRepository.save(event);
    }
}