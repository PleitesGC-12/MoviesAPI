package com.practice.demo.domain.exception;

public class MovieAlreadyExistsException extends RuntimeException {

     public MovieAlreadyExistsException(String movieTitle) {
        super("The movie: " + movieTitle + "already exists");
    }
}
