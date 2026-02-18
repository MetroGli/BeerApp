package com.example.beerapp;

import java.util.ArrayList;
import java.util.List;

public class BeerExpert {

    public List<String> getBrands(String tipo) {

        List<String> brands = new ArrayList<>();

        if (tipo.equals("Light")) {
            brands.add("Jail Pale Ale");
            brands.add("Lager Light");
        } else if (tipo.equals("Amber")) {
            brands.add("Jack Amber");
            brands.add("Red Moose");
        } else if (tipo.equals("Brown")) {
            brands.add("Brown Bear Beer");
            brands.add("Bock Brown");
        } else if (tipo.equals("Dark")) {
            brands.add("Gout Stout");
            brands.add("Dark Knight");
        }

        return brands;
    }
}
