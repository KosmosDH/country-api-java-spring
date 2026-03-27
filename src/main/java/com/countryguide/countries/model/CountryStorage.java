package com.countryguide.countries.model;

import com.countryguide.countries.storage.CountryDbEntity;

import java.util.List;
import java.util.Optional;

public interface CountryStorage {
    List<Country> findAll();

    Optional<Country> findByIsoAlpha2(String code);

    Optional<Country> findByIsoAlpha3(String code);

    Optional<Country> findByIsoNumeric(String code);

    Optional<CountryDbEntity> findEntityByIsoAlpha2(String code);

    Optional<CountryDbEntity> findEntityByIsoAlpha3(String code);

    Optional<CountryDbEntity> findEntityByIsoNumeric(String code);

    void save(Country country);

    void updateEntity(CountryDbEntity entity);

    void delete(String isoAlpha2);

    boolean existsByIsoAlpha2(String code);

    boolean existsByIsoAlpha3(String code);

    boolean existsByIsoNumeric(String code);

    boolean existsByShortName(String name);

    boolean existsByFullName(String name);

    boolean existsByShortNameAndIsoAlpha2Not(String name, String isoAlpha2);

    boolean existsByFullNameAndIsoAlpha2Not(String name, String isoAlpha2);
}
