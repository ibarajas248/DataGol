package com.ivanbarajastech.datagol.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.ivanbarajastech.datagol.clases.Equipo;
import com.ivanbarajastech.datagol.adapter.EquipoAdapter;
import com.ivanbarajastech.datagol.R;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class EquiposActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private EquipoAdapter adapter;
    private List<Equipo> listaEquipos;
    int idPais;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_equipos);

        Intent intent = getIntent();
         idPais = intent.getIntExtra("idPais", -1);  // -1 es valor por defecto si no se encuentra
        Toast.makeText(this, "ID del país recibido: " + idPais, Toast.LENGTH_SHORT).show();


        recyclerView = findViewById(R.id.recyclerEquipos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        //listaEquipos = cargarEquipos();
        listaEquipos = new ArrayList<>();
        adapter = new EquipoAdapter(this, listaEquipos);
        recyclerView.setAdapter(adapter);

// Llamar a la API para llenar la lista
        cargarEquiposDesdeAPI();

    }

    private List<Equipo> cargarEquipos() {
        List<Equipo> equipos = new ArrayList<>();
        equipos.add(new Equipo("Real Madrid", "https://football-logos.cc/spain/real-madrid/real-madrid.png"));
        equipos.add(new Equipo("FC Barcelona", "https://football-logos.cc/spain/barcelona/barcelona.png"));
        equipos.add(new Equipo("Atlético de Madrid", "https://football-logos.cc/spain/atletico-madrid/atletico-madrid.png"));
        equipos.add(new Equipo("Sevilla FC", "https://football-logos.cc/spain/sevilla/sevilla.png"));
        equipos.add(new Equipo("Real Betis", "https://football-logos.cc/spain/betis/betis.png"));
        // Agrega más equipos si deseas
        return equipos;
    }


    private void cargarEquiposDesdeAPI() {
        String url = "https://khushiconfecciones.com/dataGol/equipos/equipos.php?id_equipo="+String.valueOf(idPais);

        Log.d("API1", "Iniciando solicitud a la URL: " + url);

        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET, url, null,
                response -> {
                    Log.d("API1", "Respuesta recibida. Cantidad de elementos: " + response.length());
                    try {
                        listaEquipos.clear(); // Limpiar lista actual

                        for (int i = 0; i < response.length(); i++) {
                            JSONObject equipoJson = response.getJSONObject(i);
                            Log.d("API1", "Objeto equipo recibido: " + equipoJson.toString());

                            String nombre = equipoJson.getString("equipo"); // campo correcto
                            String imagenUrl = equipoJson.optString("url_logo_equipo", ""); // puede ser null

                            Log.d("API1", "Equipo procesado -> Nombre: " + nombre + ", Imagen: " + imagenUrl);

                            listaEquipos.add(new Equipo(nombre, imagenUrl));
                        }

                        adapter.notifyDataSetChanged(); // Actualizar RecyclerView
                        Log.d("API1", "Adaptador actualizado con " + listaEquipos.size() + " equipos");

                    } catch (Exception e) {
                        Log.e("API1", "Error al procesar JSON: " + e.getMessage());
                        e.printStackTrace();
                        Toast.makeText(this, "Error al procesar equipo", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    Log.e("API1", "Error de conexión: " + error.toString());
                    Toast.makeText(this, "Error al conectar con la API", Toast.LENGTH_SHORT).show();
                }
        );

        queue.add(jsonArrayRequest);
    }









}
