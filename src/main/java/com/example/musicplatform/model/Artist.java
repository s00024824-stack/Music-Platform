package com.example.musicplatform.model;
import java.util.List;
import java.util.ArrayList;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter

@Entity
@DiscriminatorValue("ARTIST")
public class Artist extends User {



    @Column(nullable = false, unique = true, length = 100)
    private String stageName;

    @Column(columnDefinition = "TEXT")
    private String bio ;

    @JsonIgnore
    @OneToMany(mappedBy = "artist")
    private List<Album> albums = new ArrayList<>();


    @ManyToMany
    @JoinTable(
            name = "artist_genres",
            joinColumns = @JoinColumn(name = "artist_id"),
            inverseJoinColumns = @JoinColumn(name = "genre_id")
    )
    private List<Genre> genres = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "artist")
    private List<Event> events = new ArrayList<>();
}