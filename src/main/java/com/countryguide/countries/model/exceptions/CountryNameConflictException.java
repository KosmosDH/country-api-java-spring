package com.countryguide.countries.model.exceptions;

public class CountryNameConflictException extends Exception {

    public CountryNameConflictException() {
    }

    public CountryNameConflictException(String message) {
        super(message);
    }
}