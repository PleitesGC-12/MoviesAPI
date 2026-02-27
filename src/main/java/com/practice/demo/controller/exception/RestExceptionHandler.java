package com.practice.demo.controller.exception;

import com.practice.demo.domain.exception.MovieAlreadyExistsException;
import com.practice.demo.domain.exception.MovieDoesNotExistException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(MovieAlreadyExistsException.class)
    public ResponseEntity<Error> handleException(MovieAlreadyExistsException ma) {
        Error error = new Error("movie-already-exists", ma.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MovieDoesNotExistException.class)
    public ResponseEntity<Error> handleException(MovieDoesNotExistException md) {
        Error error = new Error("movie-not-found", md.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

//    @ExceptionHandler(MethodArgumentNotValidException.class)
//    public ResponseEntity<List<Error>> handleException(MethodArgumentNotValidException mv) {
//        List<Error> errors = new ArrayList<>();
//
//        List<FieldError> fieldErrors = mv.getBindingResult().getFieldErrors();
//
//        for (FieldError fieldError : fieldErrors) {
//            String fieldName = fieldError.getField();
//            String errorMessage = fieldError.getDefaultMessage();
//
//            Error error = new Error(fieldName, errorMessage);
//
//            errors.add(error);
//        }
//
//        return ResponseEntity.badRequest().body(errors);
//    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleException(Exception ex) {
        Error error = new Error("unknown-error", ex.getMessage());

        return ResponseEntity.internalServerError().body(error);
    }
}
