package com.practice.demo.Controller;

import com.practice.demo.domain.DTO.MovieDTO;
import com.practice.demo.domain.service.MovieService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController (MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    public ResponseEntity<List<MovieDTO>> getMovies() {
        return ResponseEntity.ok(movieService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable long id) {
        MovieDTO movieDTO = movieService.getById(id);

        if (movieDTO == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The movie with id: " + id + " was not found");
        }

        return ResponseEntity.ok(movieDTO);
    }

}
