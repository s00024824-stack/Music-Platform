package com.example.musicplatform.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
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
public class Event {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank
    @Column(nullable = false, length = 150)
    private String name;

    @NotNull
    @Column(nullable = false)
    private LocalDate eventDate;

    @NotBlank
    @Column(nullable = false, length = 200)
    private String location;

    @NotNull
    @Positive
    @Column(nullable = false)
    private Integer capacity;

    @NotNull
    @PositiveOrZero
    @Column(nullable = false)
    private Double price;

    @ManyToOne
    @NotNull
    @JoinColumn(name = "artist_id")
    private Artist artist;

    @JsonIgnore
    @OneToMany(mappedBy = "event")
    private List<Booking> bookings = new ArrayList<>();

}