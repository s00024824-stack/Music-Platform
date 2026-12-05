package com.example.musicplatform.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UpdateProfileImageDTO {
    @NotBlank(message = "L'URL dell'immagine è obbligatorio")
    private String profileImageUrl;
}