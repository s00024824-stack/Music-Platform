package com.example.musicplatform.service;

import com.example.musicplatform.dto.ItunesSearchResponseDTO;
import tools.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
public class MusicExternalService {

    private final RestClient restClient = RestClient.create();
    private final ObjectMapper objectMapper;

    public MusicExternalService(ObjectMapper objectMapper) {
        this.objectMapper = objectMapper;
    }

    public ItunesSearchResponseDTO searchArtist(String artistName) {
        String rawJson = restClient.get()
                .uri("https://itunes.apple.com/search?term={term}&entity=musicArtist", artistName)
                .retrieve()
                .body(String.class);

        try {
            return objectMapper.readValue(rawJson, ItunesSearchResponseDTO.class);
        } catch (Exception e) {
            throw new RuntimeException("Errore nel parsing della risposta di iTunes", e);
        }
    }
}