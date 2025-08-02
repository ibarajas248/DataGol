package com.ivanbarajastech.datagol.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.ivanbarajastech.datagol.R;
import com.ivanbarajastech.datagol.clases.Partido;

import java.util.List;

public class PartidoAdapter extends RecyclerView.Adapter<PartidoAdapter.PartidoViewHolder> {

    private List<Partido> partidos;

    public PartidoAdapter(List<Partido> partidos) {
        this.partidos = partidos;
    }

    @NonNull
    @Override
    public PartidoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View itemView = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_partido, parent, false);
        return new PartidoViewHolder(itemView);
    }

    @Override
    public void onBindViewHolder(@NonNull PartidoViewHolder holder, int position) {
        Partido partido = partidos.get(position);
        holder.local.setText(partido.getEquipoLocal());
        holder.visitante.setText(partido.getEquipoVisitante());
        holder.golesLocal.setText(String.valueOf(partido.getGolesLocal()));
        holder.golesVisitante.setText(String.valueOf(partido.getGolesVisitante()));
        holder.tvFecha.setText("Fecha: " + partido.getFecha());
        holder.imagenLocal.setImageResource(partido.getImagenLocalResId());
        holder.imagenVisitante.setImageResource(partido.getImagenVisitanteResId());
    }

    @Override
    public int getItemCount() {
        return partidos.size();
    }

    public static class PartidoViewHolder extends RecyclerView.ViewHolder {

        TextView local, visitante, golesLocal, golesVisitante,  tvMarcador, tvFecha;
        ImageView imagenLocal, imagenVisitante;

        public PartidoViewHolder(@NonNull View itemView) {
            super(itemView);
            local = itemView.findViewById(R.id.equipoLocal);
            visitante= itemView.findViewById(R.id.equipoVisitante);
            golesLocal= itemView.findViewById(R.id.scoreLocal);
            golesVisitante= itemView.findViewById(R.id.scoreVisitante);

            tvFecha = itemView.findViewById(R.id.tvFecha);
            imagenLocal = itemView.findViewById(R.id.imagenLocal);
            imagenVisitante = itemView.findViewById(R.id.imagenVisitante);
        }
    }
}
