package com.practice.demo.domain.DTO;

import java.time.LocalDate;

public record PUTMovieDTO(
        String title,
        LocalDate releaseDate,
        Long classification
) {
}
