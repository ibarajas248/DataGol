package com.ivanbarajastech.datagol.activity;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;
import com.ivanbarajastech.datagol.R;
import com.ivanbarajastech.datagol.adapter.PartidoAdapter;
import com.ivanbarajastech.datagol.clases.Partido;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class PartidosActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private PartidoAdapter adapter;
    private List<Partido> partidos;

    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_partidos);

        recyclerView = findViewById(R.id.recyclerViewPartidos);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        partidos = new ArrayList<>();
        adapter = new PartidoAdapter(partidos);
        recyclerView.setAdapter(adapter);

        cargarPartidosDesdeAPI();
    }

    private void cargarPartidosDesdeAPI() {
        String url = "https://khushiconfecciones.com/dataGol/partidos/partidos.php";
        Log.d("API_REQUEST", "Iniciando solicitud a: " + url);

        RequestQueue queue = Volley.newRequestQueue(this);
        JsonArrayRequest request = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        Log.d("API_RESPONSE", "Respuesta recibida: " + response);

                        try {
                            partidos.clear();

                            for (int i = 0; i < response.length(); i++) {
                                JSONObject partidoJSON = response.getJSONObject(i);

                                String local = partidoJSON.optString("local", "Desconocido");
                                String visitante = partidoJSON.optString("visitante", "Desconocido");
                                String fecha = partidoJSON.optString("fecha", "Fecha desconocida");

                                // Validar goles
                                int golesLocal = 0;
                                int golesVisitante = 0;

                                try {
                                    String golesLocalStr = partidoJSON.optString("goles_local", "0");
                                    golesLocal = Integer.parseInt(golesLocalStr.equals("null") ? "0" : golesLocalStr);
                                } catch (NumberFormatException e) {
                                    Log.w("GOLES_PARSE", "Error al convertir goles_local: " + e.getMessage());
                                }

                                try {
                                    String golesVisitanteStr = partidoJSON.optString("goles_visitante", "0");
                                    golesVisitante = Integer.parseInt(golesVisitanteStr.equals("null") ? "0" : golesVisitanteStr);
                                } catch (NumberFormatException e) {
                                    Log.w("GOLES_PARSE", "Error al convertir goles_visitante: " + e.getMessage());
                                }

                                Log.d("PARTIDO", local + " vs " + visitante + " (" + fecha + ") " + golesLocal + "-" + golesVisitante);

                                Partido partido = new Partido(
                                        local,
                                        visitante,
                                        fecha,
                                        golesLocal,
                                        golesVisitante,
                                        R.drawable.barcelona,
                                        R.drawable.barcelona
                                );

                                partidos.add(partido);
                            }

                            adapter.notifyDataSetChanged();
                            Log.d("API_SUCCESS", "Partidos cargados: " + partidos.size());

                        } catch (Exception e) {
                            Log.e("API_ERROR", "Error general al procesar JSON", e);
                            Toast.makeText(getApplicationContext(), "Error al procesar datos", Toast.LENGTH_SHORT).show();
                        }
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("API_ERROR", "Error en la solicitud", error);
                        Toast.makeText(getApplicationContext(), "Error de conexión", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        queue.add(request);
    }

}
