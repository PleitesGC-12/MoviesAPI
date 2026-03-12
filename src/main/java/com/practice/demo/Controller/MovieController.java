package com.practice.demo.Controller;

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
@Tag(name = "Movies", description = "Operations about movies of MoviesPlay")
public class MovieController {

    private final MovieService movieService;

    public MovieController(MovieService movieService) {
        this.movieService = movieService;
    }

    @GetMapping
    @Operation(
            summary = "Gets all movies",
            description = "Returns a list with all the available movies in MoviesPlay",
            responses = {
                    @ApiResponse(
                            responseCode = "200",
                            description = "Movies list returned successfully",
                            content = @Content(schema = @Schema(implementation = MovieDTO.class ))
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
                @ApiResponse(responseCode = "200",
                        description = "Movie found" ,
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
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The movie with id: " + id + " was not found");
        }

        return ResponseEntity.ok(movieDTO);
    }

    @PostMapping
    @Operation(
            summary = "Adds a new movie",
            description = "Creates and saves a new movie in MoviesPlay",
            responses = {
                    @ApiResponse(responseCode = "201",
                            description = "Movie created successfully",
                            content = @Content(schema = @Schema(implementation = MovieDTO.class))
                    ),
                    @ApiResponse(responseCode = "400",
                            description = "Movie already exists or invalid data provided",
                            content = @Content
                    )
            }
    )
    public ResponseEntity<MovieDTO> add(@RequestBody @Valid MovieDTO movieDTO) {
        MovieDTO response = movieService.add(movieDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @Operation(
            summary = "Updates a movie",
            description = "Updates the info of an existing movie based on its id",
            responses = {
                    @ApiResponse(responseCode = "200",
                            description = "Movie updated successfully",
                            content = @Content(schema = @Schema(implementation = PUTMovieDTO.class))
                    ),
                    @ApiResponse(responseCode = "400",
                            description = "Invalid data provided",
                            content = @Content()
                    ),
                    @ApiResponse(responseCode = "404",
                                description = "Movie not found",
                                content = @Content()
                    )

            }
    )
    public ResponseEntity<MovieDTO> putMovie(
            @Parameter(description = "Movie identifier to update: " , example = "10")
            @PathVariable long id, @RequestBody @Valid PUTMovieDTO putMovieDTO
    ) {
        return ResponseEntity.ok(movieService.put(id, putMovieDTO));
    }

    @DeleteMapping("/{id}")
    @Operation(
            summary = "Deletes a movie",
            description = "Deletes an existing movie based on its id",
            responses = {
                    @ApiResponse(responseCode = "204",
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
            @Parameter(description = "Movie identifier to delete: ", example = "20")
            @PathVariable long id) {

        boolean wasDeleted = movieService.delete(id);

        if (wasDeleted) {
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("The movie with id: " + id + " was not found");
        }
    }

}
