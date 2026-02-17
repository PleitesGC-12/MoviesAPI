package com.practice.demo.domain.exception;

public class MovieDoesNotExist extends RuntimeException {

    public MovieDoesNotExist(long id) {
        super("The movie with the id: " + id + " does not exist");
    }
}
