package com.practice.demo.controller;

import com.practice.demo.domain.DTO.MovieDTO;
import com.practice.demo.domain.DTO.PUTMovieDTO;
import com.practice.demo.domain.service.MovieService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/movies")
@Tag(name = "Movies", description = "Operations about movies of MoviesPlay ")
public class MovieController {

    // Now we are calling movieService
    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }
    // We need to return a dto List because it ensures to show the desired data to the user
    // WE pass the object movieService with its method getAll (it will return the responseEntity object we want)
    @GetMapping
    @Operation(summary = "Gets all the movies",
            description = "Returns a list with all the movies available in MoviesPlay",
            responses = {
                @ApiResponse(
                        responseCode = "200",
                        description = "Movies list returned successfully",
                        content = @Content(schema = @Schema(implementation = MovieDTO.class))
                )
            }
    )
    public ResponseEntity<List<MovieDTO>> getMovies() {
     return ResponseEntity.ok(movieService.getAll());
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "Get a movie by id",
            description = "Returns the movie with the id specified",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Movie found",
                            content = @Content(schema = @Schema(implementation = MovieDTO.class))
                    ),
                    @ApiResponse(responseCode = "404", description = "Movie not found", content = @Content)
            }
    )
    public ResponseEntity<?> getById(
            @Parameter(description = "Movie identifier to return: ", example = "9")
            @PathVariable long id) {
        MovieDTO movieDTO = movieService.getById(id);

        if (movieDTO == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The movie with the id: " + id + " was not found");
        }

        return ResponseEntity.ok(movieDTO);
    }

    @PostMapping
    @Operation(
            summary = "Adds a new movie",
            description = "Creates and saves a new movie in MoviesPlay",
            responses = {
                    @ApiResponse(
                            responseCode = "201",
                            description = "Movie created successfully",
                            content = @Content(schema = @Schema(implementation = MovieDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Movie already exists or valid data provided",
                            content = @Content()
                    )
            }

    )
    public ResponseEntity<MovieDTO> add(@RequestBody @Valid MovieDTO movieDTO) {
        // this is the explicit way
        MovieDTO movieDTOResponse = movieService.add(movieDTO);

        return ResponseEntity.status(HttpStatus.CREATED).body(movieDTOResponse);
      // this one way  return ResponseEntity.status(HttpStatus.CREATED).body(movieService.add(movieDTO));
    }

    // Spring automatically knows it needs to validate this object before processing it or even before receiving it
    @PutMapping("/{id}")
    @Operation(
            summary = "Updates a movie",
            description = "Updates the info of an existing movie based on its id",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Movie updated successfully",
                            content = @Content(schema = @Schema(implementation = PUTMovieDTO.class))
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Movie not found",
                            content = @Content()
                    ),
                    @ApiResponse(
                            responseCode = "400",
                            description = "Invalid data provided",
                            content = @Content()
                    )
            }
    )
    public ResponseEntity<MovieDTO> putMovie(
            @Parameter(description = "Movie identifier to update: ", example = "30")
            @PathVariable long id, @RequestBody @Valid PUTMovieDTO updateMovieDTO) {
        return ResponseEntity.ok(movieService.put(id, updateMovieDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Deletes a movie",
            description = "Deletes an existing movie based on its id",
            responses = {
                    @ApiResponse(
                            responseCode = "204",
                            description = "Movie deleted successfully",
                            content = @Content()
                    ),
                    @ApiResponse(
                            responseCode = "404",
                            description = "Movie was not found",
                            content = @Content()
                    )
            }
    )
    public ResponseEntity<?> deleteMovie(
            @Parameter(description = "Movie identifier to delete: ", example = "10")
            @PathVariable long id) {

        boolean wasDeleted = movieService.delete(id);

        if (wasDeleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The movie with id: " + id + " was not found");
        }
    }
}
