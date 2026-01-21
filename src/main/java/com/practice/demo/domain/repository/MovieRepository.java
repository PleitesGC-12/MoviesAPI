package com.practice.demo.domain.repository;

import com.practice.demo.domain.DTO.MovieDTO;
import java.util.List;

public interface MovieRepository {
    // Everyone that implements this interface will be able to retrieve all the movies
    List<MovieDTO> getAll();

    MovieDTO getById(long id);
}
