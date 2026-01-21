package com.practice.demo.Controller;

import com.practice.demo.domain.DTO.MovieDTO;
import com.practice.demo.domain.service.MovieService;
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
    @GetMapping
    public List<MovieDTO> getMovies() {
     return movieService.getAll();
    }

    @GetMapping("/{id}")
    public MovieDTO getById(@PathVariable long id) {
        return movieService.getById(id);
    }

}
