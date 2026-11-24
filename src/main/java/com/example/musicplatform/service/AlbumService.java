package com.example.musicplatform.service;
import com.example.musicplatform.exception.ResourceNotFoundException;
import com.example.musicplatform.model.Album;
import com.example.musicplatform.repository.AlbumRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AlbumService {

    private final AlbumRepository albumRepository;

    @Autowired
    public AlbumService(AlbumRepository albumRepository) {
        this.albumRepository = albumRepository;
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
        albumRepository.deleteById(id);
    }

    public Album update(Long id, Album updatedAlbum) {
        Album album = getById(id);
        album.setTitle(updatedAlbum.getTitle());
        album.setCoverImageUrl(updatedAlbum.getCoverImageUrl());
        album.setReleaseDate(updatedAlbum.getReleaseDate());
        album.setArtist(updatedAlbum.getArtist());
        return albumRepository.save(album);
    }
}
