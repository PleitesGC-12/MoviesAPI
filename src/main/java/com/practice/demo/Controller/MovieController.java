package com.practice.demo.Controller;

import com.practice.demo.domain.DTO.MovieDTO;
import com.practice.demo.domain.DTO.PUTMovieDTO;
import com.practice.demo.domain.service.MovieService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/movies")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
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

    @PostMapping
    public ResponseEntity<MovieDTO> add(@RequestBody @Valid MovieDTO movieDTO) {
        MovieDTO response = movieService.add(movieDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<MovieDTO> putMovie(@PathVariable long id, @RequestBody @Valid PUTMovieDTO putMovieDTO) {
        return ResponseEntity.ok(movieService.put(id, putMovieDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteMovie(@PathVariable long id) {

        boolean wasDeleted = movieService.delete(id);

        if (wasDeleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The movie with id: " + id + " was not found");
        }
    }

}
