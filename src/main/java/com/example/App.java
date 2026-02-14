package com.example;

import java.util.Iterator;

public class App {

    public static void main(String[] args) {

        var india = new Country("India");
        var poland = new Country("Poland");
        var nigeria = new Country("Nigeria");
        var canada = new Country("Canada");
        var argentina = new Country("Argentina");

        CountryList countries = new CountryList(india, poland, nigeria, canada, argentina);
        Iterator<Country> iterator = countries.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next().getName());
        }


    }

}
