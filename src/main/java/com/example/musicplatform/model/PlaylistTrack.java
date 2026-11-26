package com.example.musicplatform.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor

public class PlaylistTrack {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime addedAt;

    @NotNull
    @PositiveOrZero
    @Column(nullable = false)
    private Integer position;

    @ManyToOne
    @NotNull
    @JoinColumn(name = "playlist_id")
    private Playlist playlist;

    @ManyToOne
    @NotNull
    @JoinColumn(name = "track_id")
    private Track track;

}