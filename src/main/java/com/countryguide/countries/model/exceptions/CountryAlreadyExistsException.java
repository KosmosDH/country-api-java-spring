package com.countryguide.countries.model.exceptions;

public class CountryAlreadyExistsException extends Exception {

    public CountryAlreadyExistsException() {
    }

    public CountryAlreadyExistsException(String message) {
        super(message);
    }
}