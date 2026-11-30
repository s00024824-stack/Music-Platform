package com.example.musicplatform.controller;

import com.example.musicplatform.dto.ItunesSearchResponseDTO;
import com.example.musicplatform.service.MusicExternalService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/music")
public class MusicController {

    private final MusicExternalService musicExternalService;

    public MusicController(MusicExternalService musicExternalService) {
        this.musicExternalService = musicExternalService;
    }

    @GetMapping("/search/{name}")
    public ResponseEntity<ItunesSearchResponseDTO> searchArtist(@PathVariable String name) {
        return ResponseEntity.ok(musicExternalService.searchArtist(name));
    }
}