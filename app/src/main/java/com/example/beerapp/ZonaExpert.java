package com.example.beerapp;

import java.util.ArrayList;
import java.util.List;

public class ZonaExpert {

    public List<String> getEstaciones(String zona) {

        List<String> estaciones = new ArrayList<>();

        if (zona.equals("Caribe")) {
            estaciones.add("Terpel");
            estaciones.add("Primax");
        } else if (zona.equals("Andina")) {
            estaciones.add("Ecopetrol");
            estaciones.add("Texaco");
        } else if (zona.equals("Pacifica")) {
            estaciones.add("Biomax");
            estaciones.add("Zeuss");
        } else if (zona.equals("Orinoquia")) {
            estaciones.add("Petromil");
        } else if (zona.equals("Amazonia")) {
            estaciones.add("Terpel Selva");
        }

        return estaciones;
    }
}
