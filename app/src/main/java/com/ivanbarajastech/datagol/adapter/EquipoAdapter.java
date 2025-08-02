package com.ivanbarajastech.datagol.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.ivanbarajastech.datagol.R;
import com.ivanbarajastech.datagol.clases.Equipo;

import java.util.List;

public class EquipoAdapter extends RecyclerView.Adapter<EquipoAdapter.ViewHolder> {

    private List<Equipo> equipos;
    private Context context;

    public EquipoAdapter(Context context, List<Equipo> equipos) {
        this.context = context;
        this.equipos = equipos;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_equipo, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Equipo equipo = equipos.get(position);
        holder.nombreEquipo.setText(equipo.getNombre());
        Glide.with(context).load(equipo.getUrlLogo()).into(holder.logoEquipo);
    }

    @Override
    public int getItemCount() {
        return equipos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView nombreEquipo;
        ImageView logoEquipo;

        public ViewHolder(View itemView) {
            super(itemView);
            nombreEquipo = itemView.findViewById(R.id.nombreEquipo);
            logoEquipo = itemView.findViewById(R.id.logoEquipo);
        }
    }
}
