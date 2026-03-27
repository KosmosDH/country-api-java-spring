package com.countryguide.countries.api.controller;

import com.countryguide.countries.model.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class CountryExceptionHandler {

    @ExceptionHandler(InvalidCountryCodeException.class)
    public ResponseEntity<?> handleInvalidCode(InvalidCountryCodeException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorMessage("400", ex.getMessage()));
    }

    @ExceptionHandler(CountryNotFoundException.class)
    public ResponseEntity<?> handleNotFound(CountryNotFoundException ex) {
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body(new ErrorMessage("404", ex.getMessage()));
    }

    @ExceptionHandler(CountryAlreadyExistsException.class)
    public ResponseEntity<?> handleAlreadyExists(CountryAlreadyExistsException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorMessage("409", ex.getMessage()));
    }

    @ExceptionHandler(CountryNameConflictException.class)
    public ResponseEntity<?> handleNameConflict(CountryNameConflictException ex) {
        return ResponseEntity
                .status(HttpStatus.CONFLICT)
                .body(new ErrorMessage("409", ex.getMessage()));
    }

    @ExceptionHandler(InvalidCountryDataException.class)
    public ResponseEntity<?> handleInvalidData(InvalidCountryDataException ex) {
        return ResponseEntity
                .status(HttpStatus.BAD_REQUEST)
                .body(new ErrorMessage("400", ex.getMessage()));
    }
}