package com.ivanbarajastech.datagol.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import com.ivanbarajastech.datagol.R;

public class activity_detalle_liga extends AppCompatActivity {

    private ImageView imagenLiga;
    private TextView nombreLiga;
    private Button btnEstadisticas;
    private Button btnEquipos;
    private Button btnVolver;
    CardView cardEquipos;
    int idPais;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_liga);
        cardEquipos = findViewById(R.id.cardEquipos);
        imagenLiga = findViewById(R.id.imagenLiga);
        nombreLiga = findViewById(R.id.nombreLiga);
        btnEstadisticas = findViewById(R.id.btnEstadisticas);
        btnEquipos = findViewById(R.id.btnEquipos);
        btnVolver = findViewById(R.id.btnVolver);

        cardEquipos.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(activity_detalle_liga.this, EquiposActivity.class);
                intent.putExtra("idPais", idPais);
                startActivity(intent);
            }
        });

        // Suponiendo que recibes los datos por Intent
        Bundle extras = getIntent().getExtras();
        if (extras != null) {
            String nombre = extras.getString("nombreLiga");
            int imagenResId = extras.getInt("imagenLiga");
            idPais = extras.getInt("idPais");
            //Toast.makeText(this, "ID del país recibido: " + idPais, Toast.LENGTH_SHORT).show();

            nombreLiga.setText(nombre);
            imagenLiga.setImageResource(imagenResId);
        }

        btnEstadisticas.setOnClickListener(v ->
                Toast.makeText(this, "Ver estadísticas", Toast.LENGTH_SHORT).show()
        );

        btnEquipos.setOnClickListener(v -> {
            Intent intent = new Intent(this, EquiposActivity.class);
            intent.putExtra("idPais", idPais);
            startActivity(intent);
        });


        btnVolver.setOnClickListener(v -> finish());
    }
}
