package com.practice.demo.domain.exception;

public class MovieDoesNotExistException extends RuntimeException {

    public MovieDoesNotExistException(long id) {
        super("The movie with the id: " + id + " does not exist");
    }
}
