package com.practice.demo.domain.DTO;

import java.time.LocalDate;

public record MovieDTO(
        Long id,
        String title,
        Integer duration,
        String genre,
        LocalDate releaseDate,
        Long classification,
        String state
) {
}
