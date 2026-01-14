package com.practice.demo.persistence;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
// MovieEntity
@Entity
@Table(name="movies")
@AllArgsConstructor
@Data
@NoArgsConstructor
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length= 150, unique = true)
    private String title;

    @Column(nullable = false, precision = 3)
    private Integer duration; // In case is null

    @Column(nullable = false, length = 40)
    private String genre;

    @Column(name = "release_date")
    private LocalDate releaseDate;

    @Column(precision = 3)
    private Long classification;

    @Column(nullable = false , precision = 3)
    private String state;

}
