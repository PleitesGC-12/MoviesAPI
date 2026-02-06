package com.practice.demo.domain.repository;

import com.practice.demo.domain.DTO.MovieDTO;
import com.practice.demo.domain.DTO.PUTMovieDTO;
import com.practice.demo.persistence.Movie;

import java.util.List;

public interface MovieRepository {
    // Everyone that implements this interface will be able to retrieve all the movies
    List<MovieDTO> getAll();

    MovieDTO getById(long id);

    // Maybe here, we can implement a request DTO
    MovieDTO save(MovieDTO movieDTO);

    // We're going to return a MOvieDTO and receive a PUTMovieDTO
    MovieDTO update(long id, PUTMovieDTO putMovieDTO);

    // Method to delete a Movie
    boolean delete(long id);
}
