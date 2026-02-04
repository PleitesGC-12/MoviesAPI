package com.practice.demo.domain.repository;

import com.practice.demo.domain.DTO.MovieDTO;
import com.practice.demo.domain.DTO.PUTMovieDTO;

import java.util.List;

public interface MovieRepository {

    List<MovieDTO> getAll();

    MovieDTO getById(long id);

    MovieDTO save(MovieDTO movieDTO);

    MovieDTO put(long id, PUTMovieDTO putMovieDTO);

    boolean delete(long id);
}
