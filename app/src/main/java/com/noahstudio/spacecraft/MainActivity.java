package com.noahstudio.spacecraft;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button Btn_jugar, Btn_acerca_de, Btn_salir;
    Dialog dialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Btn_jugar = findViewById(R.id.Btn_jugar);
        Btn_acerca_de = findViewById(R.id.Btn_acerca_de);
        Btn_salir = findViewById(R.id.Btn_salir);

        dialog = new Dialog(MainActivity.this);

        Btn_acerca_de.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                AcercaDe();
            }
        });

        Btn_salir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });
    }

    public void empezarJuego(View view){
        GamePlay gamePlay = new GamePlay(this);
        setContentView(gamePlay);
    }

    private void AcercaDe(){

        Button BtnCerrar;

        dialog.setContentView(R.layout.acerca_de);

        BtnCerrar = dialog.findViewById(R.id.BtnCerrar);

        BtnCerrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                dialog.dismiss();
            }
        });

        dialog.show();
    }

}