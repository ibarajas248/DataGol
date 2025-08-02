package com.ivanbarajastech.datagol.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;

import android.widget.Toast;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ivanbarajastech.datagol.clases.Liga;
import com.ivanbarajastech.datagol.adapter.LigaAdapter;
import com.ivanbarajastech.datagol.R;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    List<Liga> listaLigas;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        //recyclerView.setLayoutManager(new LinearLayoutManager(this));
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);

        recyclerView.setLayoutManager(gridLayoutManager);

        listaLigas = new ArrayList<>();
        listaLigas.add(new Liga("Premier League", R.drawable.premiere,1));
        listaLigas.add(new Liga("La Liga", R.drawable.laliga,21));
        listaLigas.add(new Liga("Serie A", R.drawable.seriea,1));
        listaLigas.add(new Liga("Bundesliga", R.drawable.sqasqs,1));
        listaLigas.add(new Liga("Ligue 1", R.drawable.ligue1,1));

        LigaAdapter adapter = new LigaAdapter(this, listaLigas);
        recyclerView.setAdapter(adapter);

        adapter.setOnItemClickListener(liga -> {
            Intent intent = new Intent(MainActivity.this, activity_detalle_liga.class);
            intent.putExtra("nombreLiga", liga.getNombre());
            intent.putExtra("imagenLiga", liga.getImagenResId());
            intent.putExtra("idPais", liga.getIdPais());
            startActivity(intent);
        });

        adapter.setOnItemLongClickListener(liga -> {
            Toast.makeText(this, "Long click en: " + liga.getNombre(), Toast.LENGTH_SHORT).show();
            // Puedes mostrar un diálogo de confirmación, etc.
        });

    }
}
