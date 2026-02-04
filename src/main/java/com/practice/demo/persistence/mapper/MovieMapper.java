package com.practice.demo.persistence.mapper;

import com.practice.demo.domain.DTO.MovieDTO;
import com.practice.demo.domain.DTO.PUTMovieDTO;
import com.practice.demo.persistence.Movie;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface MovieMapper {
    // In order to convert an entity into a DTO we use annotations

    @Mapping(source = "title" , target = "title")
    @Mapping(source = "duration", target = "duration")
    @Mapping(source = "genre" , target = "genre")
    @Mapping(source = "releaseDate" , target = "releaseDate")
    @Mapping(source = "classification", target = "classification")
    @Mapping(source = "state" , target = "state")
    MovieDTO toDto(Movie entity);

    List<MovieDTO> toDto(Iterable<Movie> entities);

    // Converts a DTO into a movie entity
    @InheritInverseConfiguration
    Movie toEntity(MovieDTO movieDTO);

    @Mapping(target = "title", source = "title")
    @Mapping(target = "releaseDate", source = "releaseDate")
    @Mapping(target = "classification", source = "classification")
    void updateEntityFromDTO(PUTMovieDTO updateMovieDTO, @MappingTarget Movie movie);
}
