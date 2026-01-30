package com.noahstudio.spacecraft;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class JuegoFinalizado extends AppCompatActivity {
    TextView TvPuntos, TvMaxPuntaje;
    Button Btn_menu, Btn_salir;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego_finalizado);
        TvPuntos = findViewById(R.id.TvPuntos);
        TvMaxPuntaje = findViewById(R.id.TvMaxPuntaje);
        Btn_menu = findViewById(R.id.Btn_menu);
        Btn_salir = findViewById(R.id.Btn_salir);

        int puntos = getIntent().getExtras().getInt("puntos");
        TvPuntos.setText(""+ puntos);
        sharedPreferences = getSharedPreferences("mi_pref", 0);
        int puntajeAlto = sharedPreferences.getInt("puntaje_alto", 0);
        if (puntos > puntajeAlto){
            puntajeAlto = puntos;
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.putInt("puntaje_alto", puntajeAlto);
            editor.commit();
        }
        TvMaxPuntaje.setText(""+puntajeAlto);
        Btn_menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(JuegoFinalizado.this, MainActivity.class);
                startActivity(intent);
                finish();
            }
        });

        Btn_salir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

}