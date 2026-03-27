package com.countryguide.countries.model.exceptions;

public class CountryNotFoundException extends Exception {

    public CountryNotFoundException() {
    }

    public CountryNotFoundException(String message) {
        super(message);
    }
}