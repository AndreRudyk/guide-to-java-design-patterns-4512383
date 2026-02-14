package com.example;

import java.util.Iterator;

public class CountryIterator implements Iterator<Country> {

    private final CountryList countries;
    private int index;

    public CountryIterator(CountryList countries) {
        this.countries = countries;
        index = 0;
    }

    @Override
    public boolean hasNext() {
        return index < countries.getCountries().length;
    }

    @Override
    public Country next() {
        if (hasNext()) {
            Country[] countries1 = countries.getCountries();
            return countries1[index++];
        } else {
            return null;
        }
    }
}
