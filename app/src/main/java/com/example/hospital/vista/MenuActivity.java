package com.example.hospital.vista;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hospital.R;

// Menú principal: aparece justo después de un login exitoso.
public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);

        Button btnWifi = findViewById(R.id.btnWifi);
        Button btnUbicacion = findViewById(R.id.btnUbicacion);
        Button btnRegistrarPaciente = findViewById(R.id.btnRegistrarPaciente);
        Button btnVerPacientes = findViewById(R.id.btnVerPacientes);
        Button btnVerTablas = findViewById(R.id.btnVerTablas);
        Button btnCerrarSesion = findViewById(R.id.btnCerrarSesion);

        btnWifi.setOnClickListener(v ->
                startActivity(new Intent(MenuActivity.this, WifiActivity.class)));

        btnUbicacion.setOnClickListener(v ->
                startActivity(new Intent(MenuActivity.this, UbicacionActivity.class)));

        btnRegistrarPaciente.setOnClickListener(v ->
                startActivity(new Intent(MenuActivity.this, PacienteActivity.class)));

        btnVerPacientes.setOnClickListener(v ->
                startActivity(new Intent(MenuActivity.this, VerPacientesActivity.class)));

        btnVerTablas.setOnClickListener(v ->
                startActivity(new Intent(MenuActivity.this, VerTablasActivity.class)));

        btnCerrarSesion.setOnClickListener(v -> {
            startActivity(new Intent(MenuActivity.this, LoginActivity.class));
            finish();
        });
    }
}
