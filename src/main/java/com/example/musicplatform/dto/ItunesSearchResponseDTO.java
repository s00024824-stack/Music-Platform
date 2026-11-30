package com.example.musicplatform.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.NoArgsConstructor;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
public class ItunesSearchResponseDTO {

    private Integer resultCount;
    private List<ItunesArtistDTO> results;

}