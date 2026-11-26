package com.example.musicplatform.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;


import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;


@Entity
@Getter
@Setter
@NoArgsConstructor
public class Track {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 150)
    private String title;

    @NotNull
    @Positive
    @Column(nullable = false, name = "duration_seconds")
    private Integer durationSeconds;

    private String audioUrl; // opzionale, nessun vincolo

    @NotNull
    @Column(nullable = false)
    private LocalDate releaseDate;

    @ManyToOne
    @NotNull
    @JoinColumn(name = "album_id")
    private Album album;

    @JsonIgnore
    @OneToMany(mappedBy = "track")
    private List<PlaylistTrack> playlistTracks = new ArrayList<>();



}
