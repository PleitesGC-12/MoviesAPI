package com.practice.demo.domain.repository;

import com.practice.demo.domain.DTO.MovieDTO;

import java.util.List;

public interface MovieRepository {

    List<MovieDTO> getAll();

    MovieDTO getById(long id);

    MovieDTO save(MovieDTO movieDTO);

}
