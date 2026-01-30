package com.noahstudio.spacecraft;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.util.Random;

public class Enemigo {
    Bitmap enemigo[] = new Bitmap[3];
    int enemigoCuadro = 0;
    int enemigoX, enemigoY, enemigoVelocidad;
    Random random;

    public Enemigo(Context context){
        enemigo[0] = BitmapFactory.decodeResource(context.getResources(), R.drawable.enemigo);
        enemigo[1] = BitmapFactory.decodeResource(context.getResources(), R.drawable.enemigo);
        enemigo[2] = BitmapFactory.decodeResource(context.getResources(), R.drawable.enemigo);
        random = new Random();
        reiniciarPosicion();
    }

    public void reiniciarPosicion() {
        enemigoX = random.nextInt(GamePlay.dWidth - getEnemigoAncho());
        enemigoY = -200 + random.nextInt(600)*-1;
        enemigoVelocidad = 35 + random.nextInt(16);
    }

    public Bitmap getEnemigo(int enemigoCuadro){
        return enemigo[enemigoCuadro];
    }

    public int getEnemigoAncho(){
        return enemigo[0].getWidth();
    }

    public int getEnemigoAlto(){
        return enemigo[0].getHeight();
    }
}
