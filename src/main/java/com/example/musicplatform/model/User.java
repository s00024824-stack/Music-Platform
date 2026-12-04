package com.example.musicplatform.model;

import com.example.musicplatform.model.enums.Role;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "users")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "user_type")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "L'email è obbligatoria")
    @Email(message = "Formato email non valido")
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotBlank(message = "Password è obbligatoria")
    @Size(min = 8, max = 100, message = "La password deve avere almeno 8 caratteri")
    @Column(nullable = false, length = 100)
    private String password;

    @NotBlank(message = "il nome è obbligatorio")
    @Column(nullable = false, length = 50)
    private String firstName;

    @NotBlank(message = "il cognome è obbligatorio" )
    @Column(nullable = false, length = 50)
    private String lastName;

    private String profileImageUrl;

    @Column(nullable = false)
    private LocalDate registeredAt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<Booking> bookings = new ArrayList<>();

    @JsonIgnore
    @OneToMany(mappedBy = "user")
    private List<Playlist> playlists = new ArrayList<>();

}