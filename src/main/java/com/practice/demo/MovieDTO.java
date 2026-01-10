package com.practice.demo;

import java.time.LocalDate;

public record MovieDTO(
        String title,
        Integer duration,
        String genre,
        LocalDate releaseDate,
        Long classification,
        String state
) {
}
