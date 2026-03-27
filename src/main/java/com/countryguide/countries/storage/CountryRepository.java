package com.countryguide.countries.storage;


import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface CountryRepository extends JpaRepository<CountryDbEntity, String> {

    Optional<CountryDbEntity> findByIsoAlpha2(String isoAlpha2);

    Optional<CountryDbEntity> findByIsoAlpha3(String isoAlpha3);

    Optional<CountryDbEntity> findByIsoNumeric(String isoNumeric);

    boolean existsByIsoAlpha2(String isoAlpha2);

    boolean existsByIsoAlpha3(String isoAlpha3);

    boolean existsByIsoNumeric(String isoNumeric);

    boolean existsByShortName(String shortName);

    boolean existsByFullName(String fullName);

    boolean existsByShortNameAndIsoAlpha2Not(String shortName, String isoAlpha2);

    boolean existsByFullNameAndIsoAlpha2Not(String fullName, String isoAlpha2);
}