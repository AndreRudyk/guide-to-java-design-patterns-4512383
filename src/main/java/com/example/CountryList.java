package com.example;

import java.util.Iterator;

public class CountryList implements Iterable<Country> {

    private final Country [] countries;


    public CountryList(Country... countries) {
        this.countries = countries;
    }

    public Country[] getCountries() {
        return countries;
    }

    @Override
    public Iterator<Country> iterator() {
        return new CountryIterator(this);
    }
}
