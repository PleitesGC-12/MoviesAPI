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

// This class is in charge of catching the exceptions occurred
@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(MovieAlreadyExistsException.class)
    public ResponseEntity<Error> handleException(MovieAlreadyExistsException m) {
        Error error = new Error("movie-aleready-exists" , m.getMessage());
        return ResponseEntity.badRequest().body(error);
    }

    @ExceptionHandler(MovieDoesNotExistException.class)
    public ResponseEntity<Error> handleException(MovieDoesNotExistException d) {
        Error error = new Error("movie-was-not-found", d.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    // It will display a list of errors for fields that do not comply with the validation constraints
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<Error>> handleException(MethodArgumentNotValidException ma) {
       List<Error> errors = new ArrayList<>();

       // We use a forEach to iterate through the FieldErrors list
       ma.getBindingResult().getFieldErrors().forEach(error -> {
           // we build the error message with a field name and the description
           errors.add(new Error(error.getField(), error.getDefaultMessage()));
       });

       return ResponseEntity.badRequest().body(errors);

    }

    // If our error cannot be handled by a specific Exception handler , it will be handled by a general
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleException(Exception e) { // To capture any other exception we use Exception
        Error error = new Error("unknown-error", e.getMessage());
        return ResponseEntity.internalServerError().body(error);
    }
}
