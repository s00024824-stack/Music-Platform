package com.example.musicplatform.service;

import com.example.musicplatform.dto.ArtistStatsDTO;
import com.example.musicplatform.exception.ForbiddenException;
import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Artist;
import com.example.musicplatform.model.Event;
import com.example.musicplatform.repository.EventRepository;
import com.example.musicplatform.repository.UserRepository;
import com.example.musicplatform.security.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;
    private final SecurityUtils securityUtils;

    @Autowired
    public EventService(EventRepository eventRepository, UserRepository userRepository, SecurityUtils securityUtils) {
        this.eventRepository = eventRepository;
        this.userRepository = userRepository;
        this.securityUtils = securityUtils;
    }

    public List<Event> getAll() {
        return eventRepository.findAll();
    }

    public Event getById(Long id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id " + id));
    }

    public Event create(Event event) {
        if (!securityUtils.isAdmin()) {
            Artist currentArtist = (Artist) userRepository.findByEmail(securityUtils.getCurrentUserEmail())
                    .orElseThrow(() -> new ResourceNotFoundException("Artist non trovato"));
            event.setArtist(currentArtist);
        }
        return eventRepository.save(event);
    }
    public void delete(Long id) {
        Event event = eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id " + id));

        if (!securityUtils.isAdmin() && !event.getArtist().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi cancellare un evento che non ti appartiene");
        }

        eventRepository.delete(event);
    }

    public Event update(Long id, Event updatedEvent) {
        Event event = getById(id);

        if (!securityUtils.isAdmin() && !event.getArtist().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi modificare un evento che non ti appartiene");
        }

        event.setName(updatedEvent.getName());
        event.setEventDate(updatedEvent.getEventDate());
        event.setLocation(updatedEvent.getLocation());
        event.setCapacity(updatedEvent.getCapacity());
        event.setPrice(updatedEvent.getPrice());
        return eventRepository.save(event);
    }

    public List<Event> getAllSortedByDate(String direction) {
        Sort.Direction sortDirection = direction.equalsIgnoreCase("desc")
                ? Sort.Direction.DESC
                : Sort.Direction.ASC;

        return eventRepository.findAll(Sort.by(sortDirection, "eventDate"));
    }

    public ArtistStatsDTO getArtistStats(Long artistId) {
        return eventRepository.getStatsByArtist(artistId);
    }
}