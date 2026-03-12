package com.practice.demo.Controller.exception;

import com.practice.demo.domain.exception.MovieAlreadyExistsException;
import com.practice.demo.domain.exception.MovieDoesNotExist;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.ArrayList;
import java.util.List;

@RestControllerAdvice
public class RestExceptionHandler {

    @ExceptionHandler(MovieAlreadyExistsException.class)
    public ResponseEntity<ErrorDTO> handleException(MovieAlreadyExistsException m) {
        ErrorDTO error = new ErrorDTO("movie-already-exists" , m.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

    @ExceptionHandler(MovieDoesNotExist.class)
    public ResponseEntity<ErrorDTO> handleException(MovieDoesNotExist d) {
        ErrorDTO error = new ErrorDTO("movie was not found", d.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<List<ErrorDTO>> handleException(MethodArgumentNotValidException ma) {

        List<ErrorDTO> errors = new ArrayList<>();

        ma.getBindingResult().getFieldErrors().forEach(error -> {
            errors.add(new ErrorDTO(error.getField(), error.getDefaultMessage()));
        });

        return ResponseEntity.badRequest().body(errors);
    }


    public ResponseEntity<ErrorDTO> handleException(Exception ex) {
        ErrorDTO error = new ErrorDTO("unknown-error", ex.getMessage());
        return ResponseEntity.internalServerError().body(error);
    }

}
