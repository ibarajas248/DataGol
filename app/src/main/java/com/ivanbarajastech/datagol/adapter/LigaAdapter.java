package com.ivanbarajastech.datagol.adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.ivanbarajastech.datagol.clases.Liga;
import com.ivanbarajastech.datagol.R;

import java.util.List;

public class LigaAdapter extends RecyclerView.Adapter<LigaAdapter.ViewHolder> {

    private List<Liga> listaLigas;
    private Context context;

    // Interfaces para click y long click
    public interface OnItemClickListener {
        void onItemClick(Liga liga);
    }

    public interface OnItemLongClickListener {
        void onItemLongClick(Liga liga);
    }

    private OnItemClickListener clickListener;
    private OnItemLongClickListener longClickListener;

    public LigaAdapter(Context context, List<Liga> listaLigas) {
        this.context = context;
        this.listaLigas = listaLigas;
    }

    // Setters para los listeners
    public void setOnItemClickListener(OnItemClickListener listener) {
        this.clickListener = listener;
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imagenLiga;
        TextView nombreLiga;

        public ViewHolder(View itemView) {
            super(itemView);
            imagenLiga = itemView.findViewById(R.id.imagenLiga);
            nombreLiga = itemView.findViewById(R.id.nombreLiga);
        }
    }

    @Override
    public LigaAdapter.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_liga, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Liga liga = listaLigas.get(position);
        holder.nombreLiga.setText(liga.getNombre());
        holder.imagenLiga.setImageResource(liga.getImagenResId());

        holder.itemView.setOnClickListener(v -> {
            if (clickListener != null) {
                clickListener.onItemClick(liga);
            }
        });

        holder.itemView.setOnLongClickListener(v -> {
            if (longClickListener != null) {
                longClickListener.onItemLongClick(liga);
                return true;
            }
            return false;
        });
    }

    @Override
    public int getItemCount() {
        return listaLigas.size();
    }
}
