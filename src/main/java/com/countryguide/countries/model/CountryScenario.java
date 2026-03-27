package com.countryguide.countries.model;

import com.countryguide.countries.model.exceptions.*;

import java.util.List;
import java.util.Optional;

import com.countryguide.countries.storage.CountryDbEntity;
import org.springframework.stereotype.Service;


@Service
public class CountryScenario {

    private final CountryStorage storage;

    public CountryScenario(CountryStorage storage) {
        this.storage = storage;
    }

    public List<Country> getAll() {
        return storage.findAll();
    }

    public Country get(String code)
            throws InvalidCountryCodeException, CountryNotFoundException {

        if (code == null || code.isBlank()) {
            throw new InvalidCountryCodeException("Code is null or empty");
        }

        Optional<Country> result;

        if (isAlpha2(code)) {
            result = storage.findByIsoAlpha2(code.toUpperCase());
        } else if (isAlpha3(code)) {
            result = storage.findByIsoAlpha3(code.toUpperCase());
        } else if (isNumeric(code)) {
            result = storage.findByIsoNumeric(code);
        } else {
            throw new InvalidCountryCodeException("Invalid country code format");
        }

        return result.orElseThrow(() ->
                new CountryNotFoundException("Country not found: " + code));
    }

    public void store(Country country)
            throws InvalidCountryDataException,
            CountryAlreadyExistsException,
            CountryNameConflictException {

        if (country == null) {
            throw new InvalidCountryDataException("Country is null");
        }

        if (country.getIsoAlpha2() != null)
            country.setIsoAlpha2(country.getIsoAlpha2().toUpperCase());
        if (country.getIsoAlpha3() != null)
            country.setIsoAlpha3(country.getIsoAlpha3().toUpperCase());

        if (!isAlpha2(country.getIsoAlpha2()) ||
                !isAlpha3(country.getIsoAlpha3()) ||
                !isNumeric(country.getIsoNumeric())) {
            throw new InvalidCountryDataException("Invalid country codes");
        }

        if (isBlank(country.getShortName()) || isBlank(country.getFullName())) {
            throw new InvalidCountryDataException("Names must not be empty");
        }

        if (country.getPopulation() == null || country.getPopulation() < 0 ||
                country.getSquare() == null || country.getSquare() < 0) {
            throw new InvalidCountryDataException("Population and square must be non-negative");
        }

        if (storage.existsByIsoAlpha2(country.getIsoAlpha2()) ||
                storage.existsByIsoAlpha3(country.getIsoAlpha3()) ||
                storage.existsByIsoNumeric(country.getIsoNumeric())) {
            throw new CountryAlreadyExistsException("Country with same code already exists");
        }

        if (storage.existsByShortName(country.getShortName()) ||
                storage.existsByFullName(country.getFullName())) {
            throw new CountryNameConflictException("Country name already exists");
        }

        storage.save(country);
    }

    public Country edit(String code, Country patch)
            throws InvalidCountryCodeException,
            CountryNotFoundException,
            InvalidCountryDataException,
            CountryNameConflictException {

        if (code == null || code.isBlank()) {
            throw new InvalidCountryCodeException("Code is null or empty");
        }

        CountryDbEntity entity = findEntityByCode(code)
                .orElseThrow(() -> new CountryNotFoundException("Country not found: " + code));

        if (patch.getIsoAlpha2() != null ||
                patch.getIsoAlpha3() != null ||
                patch.getIsoNumeric() != null) {
            throw new InvalidCountryDataException("Country codes cannot be changed");
        }

        if (isBlank(patch.getShortName()) || isBlank(patch.getFullName())) {
            throw new InvalidCountryDataException("Names must not be empty");
        }

        if (patch.getPopulation() == null || patch.getPopulation() < 0 ||
                patch.getSquare() == null || patch.getSquare() < 0) {
            throw new InvalidCountryDataException("Population and square must be non-negative");
        }

        String currentCode = entity.getIsoAlpha2();

        if (storage.existsByShortNameAndIsoAlpha2Not(patch.getShortName(), currentCode) ||
                storage.existsByFullNameAndIsoAlpha2Not(patch.getFullName(), currentCode)) {
            throw new CountryNameConflictException("Country name conflict");
        }

        entity.setShortName(patch.getShortName());
        entity.setFullName(patch.getFullName());
        entity.setPopulation(patch.getPopulation());
        entity.setSquare(patch.getSquare());

        storage.updateEntity(entity);

        return entity.toCountry();
    }

    public void delete(String code)
            throws InvalidCountryCodeException, CountryNotFoundException {

        if (code == null || code.isBlank()) {
            throw new InvalidCountryCodeException("Code is null or empty");
        }

        CountryDbEntity entity = findEntityByCode(code)
                .orElseThrow(() -> new CountryNotFoundException("Country not found: " + code));

        storage.delete(entity.getIsoAlpha2());
    }

    private Optional<CountryDbEntity> findEntityByCode(String code)
            throws InvalidCountryCodeException {

        if (isAlpha2(code)) {
            return storage.findEntityByIsoAlpha2(code.toUpperCase());
        }
        if (isAlpha3(code)) {
            return storage.findEntityByIsoAlpha3(code.toUpperCase());
        }
        if (isNumeric(code)) {
            return storage.findEntityByIsoNumeric(code);
        }

        throw new InvalidCountryCodeException("Invalid country code format");
    }

    private boolean isAlpha2(String code) {
        return code != null && code.matches("[A-Za-z]{2}");
    }

    private boolean isAlpha3(String code) {
        return code != null && code.matches("[A-Za-z]{3}");
    }

    private boolean isNumeric(String code) {
        return code != null && code.matches("\\d{3}");
    }

    private boolean isBlank(String s) {
        return s == null || s.isBlank();
    }
}