package com.practice.demo.persistence;

import com.practice.demo.domain.DTO.MovieDTO;
import com.practice.demo.domain.repository.MovieRepository;
import com.practice.demo.persistence.mapper.MovieMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MovieEntityRepository implements MovieRepository {

    private final MovieMapper movieMapper;
    private final MoviePersistence moviePersistence;

    public MovieEntityRepository (MoviePersistence moviePersistence, MovieMapper movieMapper) {
        this.moviePersistence = moviePersistence;
        this.movieMapper = movieMapper;
    }

    @Override // Important: You need to add the public modifier to indicate we are using the interface MovieRepository
    public List<MovieDTO> getAll() {
        return movieMapper.toDto(moviePersistence.findAll());
    }

}
