package com.ivanbarajastech.datagol.activity;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;



import android.content.Intent;
import android.widget.Button;
import android.widget.Toast;

import com.ivanbarajastech.datagol.R;

public class activity_ver_equipos extends AppCompatActivity {

    Button btnBuscarEquipo, btnVerJugadores, btnVerPartidos, btnEstadisticas, btnVolver;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_equipos);

        btnBuscarEquipo = findViewById(R.id.btnBuscarEquipo);
        btnVerJugadores = findViewById(R.id.btnVerJugadores);
        btnVerPartidos = findViewById(R.id.btnVerPartidos);
        btnEstadisticas = findViewById(R.id.btnEstadisticas);
        btnVolver = findViewById(R.id.btnVolver);

        btnBuscarEquipo.setOnClickListener(v ->
                Toast.makeText(this, "Buscar equipo no implementado", Toast.LENGTH_SHORT).show());

        btnVerJugadores.setOnClickListener(v ->
                Toast.makeText(this, "Mostrando jugadores...", Toast.LENGTH_SHORT).show());
        // Aquí puedes lanzar una nueva actividad: startActivity(new Intent(...));

        btnVerPartidos.setOnClickListener(v ->
                Toast.makeText(this, "Mostrando partidos...", Toast.LENGTH_SHORT).show());
        Intent intent = new Intent(this, PartidosActivity.class);
        startActivity(intent);

        btnEstadisticas.setOnClickListener(v ->
                Toast.makeText(this, "Mostrando estadísticas...", Toast.LENGTH_SHORT).show());

        btnVolver.setOnClickListener(v -> finish()); // Finaliza esta activity y regresa a la anterior
    }
}
