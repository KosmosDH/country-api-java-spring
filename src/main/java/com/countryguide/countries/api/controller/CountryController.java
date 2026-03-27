package com.countryguide.countries.api.controller;

import com.countryguide.countries.model.*;
import com.countryguide.countries.model.exceptions.*;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/country")
public class CountryController {

    private final CountryScenario scenario;

    public CountryController(CountryScenario scenario) {
        this.scenario = scenario;
    }

    @GetMapping
    public List<Country> getAll() {
        return scenario.getAll();
    }

    @GetMapping("/{code}")
    public Country getByCode(@PathVariable String code)
            throws InvalidCountryCodeException, CountryNotFoundException {
        return scenario.get(code);
    }

    @PostMapping
    public void create(@RequestBody Country country)
            throws InvalidCountryDataException,
            CountryAlreadyExistsException,
            CountryNameConflictException {

        scenario.store(country);
    }

    @PatchMapping("/{code}")
    public Country edit(@PathVariable String code,
                        @RequestBody Country country)
            throws InvalidCountryCodeException,
            CountryNotFoundException,
            InvalidCountryDataException,
            CountryNameConflictException {

        return scenario.edit(code, country);
    }

    @DeleteMapping("/{code}")
    public void delete(@PathVariable String code)
            throws InvalidCountryCodeException, CountryNotFoundException {

        scenario.delete(code);
    }
}