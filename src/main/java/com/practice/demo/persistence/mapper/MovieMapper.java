package com.practice.demo.persistence.mapper;

import com.practice.demo.domain.DTO.MovieDTO;
import com.practice.demo.persistence.Movie;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovieMapper {

    @Mapping(source ="title", target ="title")
    @Mapping(source = "duration" , target = "duration")
    @Mapping(source = "genre" , target = "genre")
    @Mapping(source = "releaseDate", target = "releaseDate")
    @Mapping(source = "classification" , target = "classification")
    @Mapping(source = "state", target = "state")
    MovieDTO toDTO(Movie entity);

    List<MovieDTO> toDTO(Iterable<Movie> entities);

    @InheritInverseConfiguration
    Movie toEntity(MovieDTO movieDTO);

}
