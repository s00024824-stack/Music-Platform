package com.example.musicplatform.model;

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
}