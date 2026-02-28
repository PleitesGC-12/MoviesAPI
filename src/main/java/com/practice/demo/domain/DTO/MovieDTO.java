package com.practice.demo.domain.DTO;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record MovieDTO(

        @NotBlank(message = "The title can't be empty")
        @Size(max = 150, message = "The title can't be more than 150 characters long")
        String title,

        @NotNull(message = "You must include a duration")
        @Min(value = 0 , message = "The duration must be greater than zero")
        @Max(value = 1000, message = "Movies can't last more than 1000 minutes")
        Integer duration,

        @NotBlank(message = "You must include a genre")
        @Size(max = 40 , message = "Genre can't be more than 40 characters long")
        String genre,

        @PastOrPresent(message = "The date must be from the past or the present")
        LocalDate releaseDate,

        @Min(value = 0, message = "The rating can't be less than zero")
        @Max(value = 10, message = "The rating can't be greater than ten")
        Long classification,

        @NotBlank(message = "The state must be included")
        String state
) {
}
