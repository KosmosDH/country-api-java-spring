package com.countryguide.countries.model.exceptions;

public class InvalidCountryDataException extends Exception {

    public InvalidCountryDataException() {
    }

    public InvalidCountryDataException(String message) {
        super(message);
    }
}