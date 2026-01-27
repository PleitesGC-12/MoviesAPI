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

    // Now we are calling movieService
    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }
    // We need to return a dto List because it ensures to show the desired data to the user
    // WE pass the object movieService with its method getAll (it will return the responseEntity object we want)
    @GetMapping
    public ResponseEntity<List<MovieDTO>> getMovies() {
     return ResponseEntity.ok(movieService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable long id) {
        MovieDTO movieDTO = movieService.getById(id);

        if (movieDTO == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The movie with the id: " + id + " was not found");
        }

        return ResponseEntity.ok(movieDTO);
    }

}
