package com.example.hospital.model;

// Representa una fila del JOIN pacientes + doctor + consultas,
// usado en la pantalla "Ver pacientes" (Paso 10).
public class ConsultaDetalle {
    private final String paciente;
    private final String doctor;
    private final String diagnostico;
    private final String fechaRegistro;

    public ConsultaDetalle(String paciente, String doctor, String diagnostico, String fechaRegistro) {
        this.paciente = paciente;
        this.doctor = doctor;
        this.diagnostico = diagnostico;
        this.fechaRegistro = fechaRegistro;
    }

    public String getPaciente() { return paciente; }
    public String getDoctor() { return doctor; }
    public String getDiagnostico() { return diagnostico; }
    public String getFechaRegistro() { return fechaRegistro; }
}
