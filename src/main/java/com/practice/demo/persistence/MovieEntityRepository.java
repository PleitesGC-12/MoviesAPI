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

    public MovieEntityRepository (MovieMapper movieMapper, MoviePersistence moviePersistence ) {
        this.movieMapper = movieMapper;
        this.moviePersistence = moviePersistence;
    }

    @Override
    public List<MovieDTO> getAll() {
        return movieMapper.toDTO(moviePersistence.findAll());
    }

    @Override
    public MovieDTO getById(long id) {
        // The key here is that findById is a method from CrudRepository
        Movie movie = moviePersistence.findById(id).orElse(null);
        return movieMapper.toDTO(movie);
    }

}
