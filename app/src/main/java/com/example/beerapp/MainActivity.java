package com.example.beerapp;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private Spinner spinnerModo;
    private Spinner spinnerOpciones;
    private TextView textResultado;

    private BeerExpert beerExpert = new BeerExpert();
    private ZonaExpert zonaExpert = new ZonaExpert();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        spinnerModo = findViewById(R.id.spinnerModo);
        spinnerOpciones = findViewById(R.id.spinnerOpciones);
        textResultado = findViewById(R.id.textResultado);

        cargarOpciones();

        spinnerModo.setOnItemSelectedListener(new android.widget.AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(android.widget.AdapterView<?> parent, View view, int position, long id) {
                cargarOpciones();
            }

            @Override
            public void onNothingSelected(android.widget.AdapterView<?> parent) {

            }
        });
    }

    private void cargarOpciones() {

        String modo = spinnerModo.getSelectedItem().toString();

        int arrayId;

        if (modo.equals("Cervezas")) {
            arrayId = R.array.cervezas;
        } else {
            arrayId = R.array.zonas;
        }

        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this,
                arrayId,
                android.R.layout.simple_spinner_item
        );

        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerOpciones.setAdapter(adapter);
    }

    public void onClickBuscar(View view) {

        String modo = spinnerModo.getSelectedItem().toString();
        String opcion = spinnerOpciones.getSelectedItem().toString();

        List<String> resultados;

        if (modo.equals("Cervezas")) {
            resultados = beerExpert.getBrands(opcion);
        } else {
            resultados = zonaExpert.getEstaciones(opcion);
        }

        StringBuilder resultadoTexto = new StringBuilder();

        for (String r : resultados) {
            resultadoTexto.append(r).append("\n");
        }

        textResultado.setText(resultadoTexto.toString());
    }
}
