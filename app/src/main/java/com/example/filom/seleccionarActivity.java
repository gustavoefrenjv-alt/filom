package com.example.filom;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class seleccionarActivity extends AppCompatActivity {

    private ConstraintLayout mainLayout;
    private Spinner colorSpinner;
    private Button aplicaColorButton;
    private Button agregarButton;
    private String[] colorValues;
    private int selectedColor;

    private static final String PREFS_NAME = "ColorPrefs";
    private static final String KEY_NOMBRES = "nombres_colores";
    private static final String KEY_VALORES = "valores_hex";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_seleccionar);

        mainLayout = findViewById(R.id.main);
        colorSpinner = findViewById(R.id.spinner);
        aplicaColorButton = findViewById(R.id.button);
        agregarButton = findViewById(R.id.button2);

        cargarColores();

        colorSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                if (colorValues.length > position) {
                    String hexColor = colorValues[position];
                    try {
                        selectedColor = Color.parseColor(hexColor);
                    } catch (IllegalArgumentException e) {
                        selectedColor = Color.WHITE;
                    }
                }
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        aplicaColorButton.setOnClickListener(v -> {
            mainLayout.setBackgroundColor(selectedColor);
        });

        agregarButton.setOnClickListener(v -> {
            Intent intent = new Intent(seleccionarActivity.this, integrarActivity.class);
            startActivity(intent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(mainLayout, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarColores();
    }

    private void cargarColores() {
        String[] nombresIniciales = getResources().getStringArray(R.array.colores_agregados);
        String[] valoresIniciales = getResources().getStringArray(R.array.valores_colores);

        List<String> listaNombres = new ArrayList<>(Arrays.asList(nombresIniciales));
        List<String> listaValores = new ArrayList<>(Arrays.asList(valoresIniciales));

        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        Set<String> nombresGuardados = prefs.getStringSet(KEY_NOMBRES, new HashSet<>());
        Set<String> valoresGuardados = prefs.getStringSet(KEY_VALORES, new HashSet<>());

        listaNombres.addAll(nombresGuardados);
        listaValores.addAll(valoresGuardados);

        colorValues = listaValores.toArray(new String[0]);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, listaNombres);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        colorSpinner.setAdapter(adapter);

        if (!listaValores.isEmpty()) {
            try {
                selectedColor = Color.parseColor(colorValues[0]);
            } catch (IllegalArgumentException ignored) {
                selectedColor = Color.WHITE;
            }
        } else {
            selectedColor = Color.WHITE;
        }
    }
}