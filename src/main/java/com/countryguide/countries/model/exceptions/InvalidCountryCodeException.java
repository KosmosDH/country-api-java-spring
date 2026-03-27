package com.countryguide.countries.model.exceptions;

public class InvalidCountryCodeException extends Exception {

    public InvalidCountryCodeException() {
    }

    public InvalidCountryCodeException(String message) {
        super(message);
    }
}