package com.countryguide.countries.storage;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import com.countryguide.countries.model.*;

@Entity
@Table(name = "countries")
public class CountryDbEntity {

    @Id
    @Column(name = "iso_alpha2", nullable = false, unique = true, length = 2)
    private String isoAlpha2;

    @Column(name = "short_name", nullable = false, unique = true)
    private String shortName;

    @Column(name = "full_name", nullable = false, unique = true)
    private String fullName;

    @Column(name = "iso_alpha3", nullable = false, unique = true, length = 3)
    private String isoAlpha3;

    @Column(name = "iso_numeric", nullable = false, unique = true, length = 3)
    private String isoNumeric;

    @Column(name = "population", nullable = false)
    private Long population;

    @Column(name = "square", nullable = false)
    private Long square;

    public CountryDbEntity() {
    }

    public CountryDbEntity(String isoAlpha2,
                           String shortName,
                           String fullName,
                           String isoAlpha3,
                           String isoNumeric,
                           Long population,
                           Long square) {
        this.isoAlpha2 = isoAlpha2;
        this.shortName = shortName;
        this.fullName = fullName;
        this.isoAlpha3 = isoAlpha3;
        this.isoNumeric = isoNumeric;
        this.population = population;
        this.square = square;
    }

    public static CountryDbEntity fromCountry(Country country) {
        return new CountryDbEntity(
                country.getIsoAlpha2(),
                country.getShortName(),
                country.getFullName(),
                country.getIsoAlpha3(),
                country.getIsoNumeric(),
                country.getPopulation(),
                country.getSquare()
        );
    }

    public Country toCountry() {
        return new Country(
                shortName,
                fullName,
                isoAlpha2,
                isoAlpha3,
                isoNumeric,
                population,
                square
        );
    }

    public String getIsoAlpha2() {
        return isoAlpha2;
    }

    public void setIsoAlpha2(String isoAlpha2) {
        this.isoAlpha2 = isoAlpha2;
    }

    public String getShortName() {
        return shortName;
    }

    public void setShortName(String shortName) {
        this.shortName = shortName;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getIsoAlpha3() {
        return isoAlpha3;
    }

    public void setIsoAlpha3(String isoAlpha3) {
        this.isoAlpha3 = isoAlpha3;
    }

    public String getIsoNumeric() {
        return isoNumeric;
    }

    public void setIsoNumeric(String isoNumeric) {
        this.isoNumeric = isoNumeric;
    }

    public Long getPopulation() {
        return population;
    }

    public void setPopulation(Long population) {
        this.population = population;
    }

    public Long getSquare() {
        return square;
    }

    public void setSquare(Long square) {
        this.square = square;
    }
}