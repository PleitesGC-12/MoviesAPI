package com.practice.demo.Controller;

import com.practice.demo.Model.Movie;
import com.practice.demo.persistence.MoviePersistence;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RequestMapping("/movies")
@RestController
public class MovieController {

    /*The controller invokes the Movie Entity, this is a bad practice
     because we are generating strong coupling, and we are exposing
      all the data from the database*/
    private final MoviePersistence crudMovie;

    public MovieController(MoviePersistence crudMovie) {
        this.crudMovie = crudMovie;
    }

    @GetMapping
    public List<Movie> getMovies() {
     return (List<Movie>) crudMovie.findAll();
    }

}
