package com.example.hospital.adaptador;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hospital.R;
import com.example.hospital.model.ConsultaDetalle;

import java.util.List;

public class ConsultaDetalleAdapter extends RecyclerView.Adapter<ConsultaDetalleAdapter.ViewHolder> {

    private final List<ConsultaDetalle> datos;

    public ConsultaDetalleAdapter(List<ConsultaDetalle> datos) {
        this.datos = datos;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_consulta_detalle, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        ConsultaDetalle item = datos.get(position);
        holder.txtPacienteDoctor.setText(item.getPaciente() + "  —  Dr(a). " + item.getDoctor());
        holder.txtDiagnostico.setText("Diagnóstico: " + item.getDiagnostico());
        holder.txtFecha.setText(item.getFechaRegistro());
    }

    @Override
    public int getItemCount() {
        return datos.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView txtPacienteDoctor, txtDiagnostico, txtFecha;

        ViewHolder(@NonNull View itemView) {
            super(itemView);
            txtPacienteDoctor = itemView.findViewById(R.id.txtPacienteDoctor);
            txtDiagnostico = itemView.findViewById(R.id.txtDiagnostico);
            txtFecha = itemView.findViewById(R.id.txtFecha);
        }
    }
}
