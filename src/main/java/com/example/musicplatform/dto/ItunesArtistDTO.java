package com.example.musicplatform.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

@Getter
@Setter
@NoArgsConstructor
public class ItunesArtistDTO {

    private String artistName;
    private Long artistId;
    private String primaryGenreName;

}