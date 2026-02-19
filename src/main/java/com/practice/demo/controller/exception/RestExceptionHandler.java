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
        // Creating the list of errors we are going to show
        List<Error> errors = new ArrayList<>();

        // We create a list to store the errors returned by the validations
        List<FieldError> fieldErrors = ma.getBindingResult().getFieldErrors();

        // We traverse the fieldErrors list in order to capture the fieldName and the message
        for (FieldError fieldError : fieldErrors) {
            // Th fieldName and the errorMessage are going to be part of the error object
            String fieldName = fieldError.getField();
            String errorMessage = fieldError.getDefaultMessage();

            // We create the error object based on the fieldName and the description
            Error error = new Error(fieldName, errorMessage);
            // We add the error into the original list "errors" to show it to the user
            errors.add(error);
        }

        return ResponseEntity.badRequest().body(errors);
    }

    // If our error cannot be handled by a specific Exception handler , it will be handled by a general
    @ExceptionHandler(Exception.class)
    public ResponseEntity<Error> handleException(Exception e) { // To capture any other exception we use Exception
        Error error = new Error("unknown-error", e.getMessage());
        return ResponseEntity.internalServerError().body(error);
    }
}
