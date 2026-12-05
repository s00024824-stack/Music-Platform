package com.example.musicplatform.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ArtistStatsDTO {
    private Long totalEvents;
    private Double averagePrice;
}

