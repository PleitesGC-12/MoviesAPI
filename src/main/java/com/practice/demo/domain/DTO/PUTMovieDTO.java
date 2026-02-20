package com.practice.demo.domain.DTO;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record PUTMovieDTO(

        @NotBlank(message = "You must include a title")
        String title,

        @PastOrPresent(message = "The release date must be from the past or present")
        LocalDate releaseDate,

        @Min(value = 0 , message = "The rating can't be less than zero")
        @Max(value = 10, message = "The rating can't be greater than ten")
        Long classification
) {
}
