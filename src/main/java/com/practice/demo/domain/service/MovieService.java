package com.practice.demo.domain.service;

import com.practice.demo.domain.DTO.PUTMovieDTO;
import com.practice.demo.domain.repository.MovieRepository;
import com.practice.demo.domain.DTO.MovieDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MovieService {

    private final MovieRepository movieRepository;

    public MovieService (MovieRepository movieRepository) {
        this.movieRepository = movieRepository;
    }

    public List<MovieDTO> getAll() {
        return movieRepository.getAll();
    }

    public MovieDTO getById(long id) {
        return movieRepository.getById(id);
    }

    public MovieDTO add(MovieDTO movieDTO) {
        return movieRepository.save(movieDTO);
    }

    public MovieDTO put(long id, PUTMovieDTO updateMovieDTO) {
        return movieRepository.update(id, updateMovieDTO);
    }

    public boolean delete(long id) {
        return movieRepository.delete(id);
    }
}
