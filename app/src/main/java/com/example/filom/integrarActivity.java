package com.example.filom;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Color;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import java.util.HashSet;
import java.util.Set;

public class integrarActivity extends AppCompatActivity {

    private EditText editTextNombreColor;
    private EditText editTextValorHexa;
    private Button btnAgregar;
    private Button btnCancelar;

    private static final String PREFS_NAME = "ColorPrefs";
    private static final String KEY_NOMBRES = "nombres_colores";
    private static final String KEY_VALORES = "valores_hex";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_integrar);

        editTextNombreColor = findViewById(R.id.editTextText);
        editTextValorHexa = findViewById(R.id.editTextText2);
        btnAgregar = findViewById(R.id.button3);
        btnCancelar = findViewById(R.id.button4);

        btnAgregar.setOnClickListener(v -> agregarNuevoColor());

        btnCancelar.setOnClickListener(v -> {
            finish();
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void agregarNuevoColor() {
        String nombre = editTextNombreColor.getText().toString().trim();
        String valorHex = editTextValorHexa.getText().toString().trim();

        if (nombre.isEmpty() || valorHex.isEmpty()) {
            Toast.makeText(this, "Debe ingresar el nombre y el valor HEX.", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            Color.parseColor(valorHex);
        } catch (IllegalArgumentException e) {
            Toast.makeText(this, "Valor HEX no válido. Ejemplo: #FF00AA.", Toast.LENGTH_LONG).show();
            return;
        }

        guardarColor(nombre, valorHex);

        Toast.makeText(this, "Color '" + nombre + "' agregado exitosamente.", Toast.LENGTH_SHORT).show();

        editTextNombreColor.setText("");
        editTextValorHexa.setText("");

        setResult(RESULT_OK, new Intent());
        finish();
    }

    private void guardarColor(String nombre, String valorHex) {
        SharedPreferences prefs = getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE);
        SharedPreferences.Editor editor = prefs.edit();

        Set<String> nombresSet = prefs.getStringSet(KEY_NOMBRES, new HashSet<>());
        Set<String> valoresSet = prefs.getStringSet(KEY_VALORES, new HashSet<>());

        nombresSet.add(nombre);
        valoresSet.add(valorHex);

        editor.putStringSet(KEY_NOMBRES, nombresSet);
        editor.putStringSet(KEY_VALORES, valoresSet);
        editor.apply();
    }
}