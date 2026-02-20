package com.practice.demo.persistence;

import com.practice.demo.domain.DTO.MovieDTO;
import com.practice.demo.domain.DTO.PUTMovieDTO;

import com.practice.demo.domain.exception.MovieAlreadyExistsException;
import com.practice.demo.domain.exception.MovieDoesNotExist;
import com.practice.demo.domain.repository.MovieRepository;
import com.practice.demo.persistence.mapper.MovieMapper;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class MovieEntityRepository implements MovieRepository {

    private final MoviePersistence moviePersistence;
    private final MovieMapper movieMapper;

    public MovieEntityRepository(MoviePersistence moviePersistence, MovieMapper movieMapper) {
        this.moviePersistence = moviePersistence;
        this.movieMapper = movieMapper;
    }

    @Override
    public List<MovieDTO> getAll() {
        return movieMapper.toDTO(moviePersistence.findAll());
    }

    @Override
    public MovieDTO getById(long id) {
        Movie movie = moviePersistence.findById(id).orElse(null);

        if (movie == null) {
            throw new MovieDoesNotExist(id);
        }
        return movieMapper.toDTO(movie);
    }

    @Override
    public MovieDTO save(MovieDTO movieDTO) {

        if (moviePersistence.findFirstByTitle(movieDTO.title()) != null) {
            throw new MovieAlreadyExistsException(movieDTO.title());
        }
        Movie movie = movieMapper.toEntity(movieDTO);
        return movieMapper.toDTO(moviePersistence.save(movie));
    }

    @Override
    public MovieDTO put(long id, PUTMovieDTO putMovieDTO) {
        Movie movie = moviePersistence.findById(id).orElse(null);

        if (movie == null)  {
            throw new MovieDoesNotExist(id); // instead of returning null we throw an exception
        }

        movie.setTitle(putMovieDTO.title());
        movie.setClassification(putMovieDTO.classification());
        movie.setReleaseDate(putMovieDTO.releaseDate());

        return movieMapper.toDTO(moviePersistence.save(movie));
    }

    @Override
    public boolean delete(long id) {
        if (moviePersistence.existsById(id)) {
            moviePersistence.deleteById(id);
            return true;
        } else {
            throw new MovieDoesNotExist(id);
        }
    }

}
