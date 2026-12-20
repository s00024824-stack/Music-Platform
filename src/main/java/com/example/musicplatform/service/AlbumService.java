package com.example.musicplatform.service;

import com.example.musicplatform.exception.ForbiddenException;
import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Album;
import com.example.musicplatform.repository.AlbumRepository;
import com.example.musicplatform.security.SecurityUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AlbumService {

    private final AlbumRepository albumRepository;
    private final SecurityUtils securityUtils;

    @Autowired
    public AlbumService(AlbumRepository albumRepository, SecurityUtils securityUtils) {
        this.albumRepository = albumRepository;
        this.securityUtils = securityUtils;
    }

    public List<Album> getAll() {
        return albumRepository.findAll();
    }

    public Album getById(Long id) {
        return albumRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Album not found with id " + id));
    }

    public Album create(Album album) {
        return albumRepository.save(album);
    }

    public void delete(Long id) {
        Album album = albumRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Album not found with id " + id));

        if (!securityUtils.isAdmin() && !album.getArtist().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi cancellare un album che non ti appartiene");
        }

        albumRepository.delete(album);
    }
    public Album update(Long id, Album updatedAlbum) {
        Album album = getById(id);

        if (!securityUtils.isAdmin() && !album.getArtist().getEmail().equals(securityUtils.getCurrentUserEmail())) {
            throw new ForbiddenException("Non puoi modificare un album che non ti appartiene");
        }

        album.setTitle(updatedAlbum.getTitle());
        album.setCoverImageUrl(updatedAlbum.getCoverImageUrl());
        album.setReleaseDate(updatedAlbum.getReleaseDate());
        album.setArtist(updatedAlbum.getArtist());
        return albumRepository.save(album);
    }


}