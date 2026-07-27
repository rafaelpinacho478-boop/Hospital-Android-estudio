package com.example.hospital.vista;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hospital.R;
import com.example.hospital.adaptador.ConsultaDetalleAdapter;
import com.example.hospital.controlador.PacienteController;
import com.example.hospital.model.ConsultaDetalle;

import java.util.List;

public class VerPacientesActivity extends AppCompatActivity {

    private RecyclerView recyclerPacientes;
    private TextView txtVacio;
    private PacienteController pacienteController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_pacientes);

        recyclerPacientes = findViewById(R.id.recyclerPacientes);
        txtVacio = findViewById(R.id.txtVacio);
        pacienteController = new PacienteController(this);

        recyclerPacientes.setLayoutManager(new LinearLayoutManager(this));
        cargarPacientes();
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarPacientes(); // refresca por si acabas de registrar un paciente nuevo
    }

    private void cargarPacientes() {
        List<ConsultaDetalle> lista = pacienteController.obtenerPacientesConDoctor();

        if (lista.isEmpty()) {
            txtVacio.setVisibility(TextView.VISIBLE);
            recyclerPacientes.setVisibility(RecyclerView.GONE);
        } else {
            txtVacio.setVisibility(TextView.GONE);
            recyclerPacientes.setVisibility(RecyclerView.VISIBLE);
            recyclerPacientes.setAdapter(new ConsultaDetalleAdapter(lista));
        }
    }
}
