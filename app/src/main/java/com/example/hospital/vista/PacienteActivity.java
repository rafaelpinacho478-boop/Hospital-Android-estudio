package com.example.hospital.vista;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.text.InputFilter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hospital.R;
import com.example.hospital.controlador.PacienteController;

import java.util.Calendar;
import java.util.Locale;
import java.util.regex.Pattern;

public class PacienteActivity extends AppCompatActivity {

    // Solo letras (incluye acentos y ñ) y espacios para los apellidos
    private static final Pattern PATRON_APELLIDO =
            Pattern.compile("^[a-zA-ZÀ-ÿñÑ ]+$");

    // Formato de fecha: YYYY-MM-DD (solo números y guiones)
    private static final Pattern PATRON_FECHA =
            Pattern.compile("^\\d{4}-\\d{2}-\\d{2}$");

    // Solo una letra M o F (mayúscula o minúscula)
    private static final Pattern PATRON_GENERO =
            Pattern.compile("^[MFmf]$");

    private EditText edtNombre, edtApellidoP, edtApellidoM, edtFechaNacimiento,
            edtEdad, edtGenero, edtPeso;
    private Button btnGuardarPaciente;
    private PacienteController pacienteController;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_paciente);

        edtNombre = findViewById(R.id.edtNombre);
        edtApellidoP = findViewById(R.id.edtApellidoP);
        edtApellidoM = findViewById(R.id.edtApellidoM);
        edtFechaNacimiento = findViewById(R.id.edtFechaNacimiento);
        edtEdad = findViewById(R.id.edtEdad);
        edtGenero = findViewById(R.id.edtGenero);
        edtPeso = findViewById(R.id.edtPeso);
        btnGuardarPaciente = findViewById(R.id.btnGuardarPaciente);

        pacienteController = new PacienteController(this);

        // Bloquea números en los apellidos mientras el usuario escribe
        InputFilter filtroSoloLetras = (source, start, end, dest, dstart, dend) -> {
            for (int i = start; i < end; i++) {
                if (!Character.isLetter(source.charAt(i)) && source.charAt(i) != ' ') {
                    return "";
                }
            }
            return null; // acepta el texto sin cambios
        };
        edtNombre.setFilters(new InputFilter[]{filtroSoloLetras});
        edtApellidoP.setFilters(new InputFilter[]{filtroSoloLetras});
        edtApellidoM.setFilters(new InputFilter[]{filtroSoloLetras});

        // Fecha de nacimiento: se elige con un calendario, así no se puede escribir mal
        edtFechaNacimiento.setFocusable(false);
        edtFechaNacimiento.setClickable(true);
        edtFechaNacimiento.setOnClickListener(v -> mostrarSelectorFecha());

        // Género: solo una letra, M o F
        InputFilter filtroGenero = (source, start, end, dest, dstart, dend) -> {
            for (int i = start; i < end; i++) {
                char c = Character.toUpperCase(source.charAt(i));
                if (c != 'M' && c != 'F') {
                    return "";
                }
            }
            return null;
        };
        edtGenero.setFilters(new InputFilter[]{
                filtroGenero, new InputFilter.LengthFilter(1)});

        // No deja escribir una edad mayor a 120, aunque el usuario intente teclearla
        InputFilter filtroEdadMax = (source, start, end, dest, dstart, dend) -> {
            String resultado = dest.subSequence(0, dstart).toString()
                    + source.subSequence(start, end)
                    + dest.subSequence(dend, dest.length());
            if (resultado.isEmpty()) return null;
            try {
                if (Integer.parseInt(resultado) > 120) return "";
            } catch (NumberFormatException e) {
                return "";
            }
            return null;
        };
        edtEdad.setFilters(new InputFilter[]{
                filtroEdadMax, new InputFilter.LengthFilter(3)});

        // No deja escribir un peso mayor a 200, aunque el usuario intente teclearlo
        InputFilter filtroPesoMax = (source, start, end, dest, dstart, dend) -> {
            String resultado = dest.subSequence(0, dstart).toString()
                    + source.subSequence(start, end)
                    + dest.subSequence(dend, dest.length());
            if (resultado.isEmpty() || resultado.equals(".")) return null;
            try {
                if (Double.parseDouble(resultado) > 200) return "";
            } catch (NumberFormatException e) {
                return "";
            }
            return null;
        };
        edtPeso.setFilters(new InputFilter[]{
                filtroPesoMax, new InputFilter.LengthFilter(6)});

        btnGuardarPaciente.setOnClickListener(v -> guardarPaciente());
    }

    private void mostrarSelectorFecha() {
        Calendar hoy = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, anio, mes, diaDelMes) -> {
                    // mes viene de 0 a 11, por eso se le suma 1
                    String fecha = String.format(Locale.getDefault(),
                            "%04d-%02d-%02d", anio, mes + 1, diaDelMes);
                    edtFechaNacimiento.setText(fecha);
                },
                hoy.get(Calendar.YEAR),
                hoy.get(Calendar.MONTH),
                hoy.get(Calendar.DAY_OF_MONTH)
        );

        // No permite elegir una fecha futura para la fecha de nacimiento
        dialog.getDatePicker().setMaxDate(System.currentTimeMillis());
        dialog.show();
    }

    private void guardarPaciente() {
        String nombre = edtNombre.getText().toString().trim();
        String apellidoP = edtApellidoP.getText().toString().trim();
        String apellidoM = edtApellidoM.getText().toString().trim();
        String fechaNac = edtFechaNacimiento.getText().toString().trim();
        String edadTexto = edtEdad.getText().toString().trim();
        String genero = edtGenero.getText().toString().trim();
        String pesoTexto = edtPeso.getText().toString().trim();

        if (nombre.isEmpty() || apellidoP.isEmpty() || apellidoM.isEmpty()
                || fechaNac.isEmpty() || edadTexto.isEmpty() || genero.isEmpty()
                || pesoTexto.isEmpty()) {
            Toast.makeText(this, "Completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!PATRON_APELLIDO.matcher(nombre).matches()) {
            Toast.makeText(this, "El nombre solo debe contener letras",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!PATRON_APELLIDO.matcher(apellidoP).matches()
                || !PATRON_APELLIDO.matcher(apellidoM).matches()) {
            Toast.makeText(this, "Los apellidos solo deben contener letras",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!PATRON_FECHA.matcher(fechaNac).matches()) {
            Toast.makeText(this, "La fecha de nacimiento debe tener el formato YYYY-MM-DD",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (!PATRON_GENERO.matcher(genero).matches()) {
            Toast.makeText(this, "El género solo debe ser M o F",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        int edad;
        double peso;
        try {
            edad = Integer.parseInt(edadTexto);
            peso = Double.parseDouble(pesoTexto);
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Edad y peso deben ser números", Toast.LENGTH_SHORT).show();
            return;
        }

        if (edad <= 0 || edad > 120) {
            Toast.makeText(this, "La edad debe ser un valor entre 1 y 120",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        if (peso <= 0 || peso > 200) {
            Toast.makeText(this, "El peso debe ser un valor entre 1 y 200 kg",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        long idPaciente = pacienteController.guardarPaciente(
                nombre, apellidoP, apellidoM, fechaNac, edad, genero, peso);

        if (idPaciente != -1) {
            Toast.makeText(this, "Paciente guardado. Registra su consulta abajo.",
                    Toast.LENGTH_SHORT).show();

            // Deshabilita el formulario para no duplicar el registro por accidente
            btnGuardarPaciente.setEnabled(false);

            ConsultaFragment fragment = ConsultaFragment.newInstance((int) idPaciente);
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.fragment_container, fragment)
                    .commit();
        } else {
            Toast.makeText(this, "No se pudo guardar el paciente", Toast.LENGTH_SHORT).show();
        }
    }
}
