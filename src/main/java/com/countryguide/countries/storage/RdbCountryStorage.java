package com.countryguide.countries.storage;

import com.countryguide.countries.model.*;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class RdbCountryStorage implements CountryStorage {

    private final CountryRepository countryRepository;

    public RdbCountryStorage(CountryRepository countryRepository) {
        this.countryRepository = countryRepository;
    }

    @Override
    public List<Country> findAll() {
        return countryRepository.findAll()
                .stream()
                .map(CountryDbEntity::toCountry)
                .toList();
    }

    @Override
    public Optional<Country> findByIsoAlpha2(String code) {
        return countryRepository.findByIsoAlpha2(code)
                .map(CountryDbEntity::toCountry);
    }

    @Override
    public Optional<Country> findByIsoAlpha3(String code) {
        return countryRepository.findByIsoAlpha3(code)
                .map(CountryDbEntity::toCountry);
    }

    @Override
    public Optional<Country> findByIsoNumeric(String code) {
        return countryRepository.findByIsoNumeric(code)
                .map(CountryDbEntity::toCountry);
    }

    @Override
    public Optional<CountryDbEntity> findEntityByIsoAlpha2(String code) {
        return countryRepository.findByIsoAlpha2(code);
    }

    @Override
    public Optional<CountryDbEntity> findEntityByIsoAlpha3(String code) {
        return countryRepository.findByIsoAlpha3(code);
    }

    @Override
    public Optional<CountryDbEntity> findEntityByIsoNumeric(String code) {
        return countryRepository.findByIsoNumeric(code);
    }

    @Override
    public void save(Country country) {
        countryRepository.save(CountryDbEntity.fromCountry(country));
    }

    @Override
    public void updateEntity(CountryDbEntity entity) {
        countryRepository.save(entity);
    }

    @Override
    public void delete(String isoAlpha2) {
        countryRepository.findByIsoAlpha2(isoAlpha2)
                .ifPresent(countryRepository::delete);
    }

    @Override
    public boolean existsByIsoAlpha2(String code) {
        return countryRepository.existsByIsoAlpha2(code);
    }

    @Override
    public boolean existsByIsoAlpha3(String code) {
        return countryRepository.existsByIsoAlpha3(code);
    }

    @Override
    public boolean existsByIsoNumeric(String code) {
        return countryRepository.existsByIsoNumeric(code);
    }

    @Override
    public boolean existsByShortName(String name) {
        return countryRepository.existsByShortName(name);
    }

    @Override
    public boolean existsByFullName(String name) {
        return countryRepository.existsByFullName(name);
    }

    @Override
    public boolean existsByShortNameAndIsoAlpha2Not(String name, String isoAlpha2) {
        return countryRepository.existsByShortNameAndIsoAlpha2Not(name, isoAlpha2);
    }

    @Override
    public boolean existsByFullNameAndIsoAlpha2Not(String name, String isoAlpha2) {
        return countryRepository.existsByFullNameAndIsoAlpha2Not(name, isoAlpha2);
    }
}