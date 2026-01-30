package com.noahstudio.spacecraft;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;

import androidx.core.content.res.ResourcesCompat;

import java.util.ArrayList;
import java.util.Random;

public class GamePlay extends View {

    Bitmap background, ground, nave;
    Rect rectBackground, rectGround;
    Context context;
    Handler handler;
    final long ActualizarMilisegundos = 30;
    Runnable runnable;
    Paint colorTexto = new Paint();
    Paint salud = new Paint();
    float texto_tamanio = 120;
    int puntos = 0;
    int vida = 3;
    static int dWidth, dHeight;
    Random random;
    float naveX, naveY;
    float oldX;
    float oldNavex;
    ArrayList<Enemigo> enemigos;
    ArrayList<Explosion> explosiones;



    public GamePlay(Context context) {
        super(context);
        this.context = context;
        background = BitmapFactory.decodeResource(getResources(),R.drawable.background);
        ground = BitmapFactory.decodeResource(getResources(),R.drawable.ground);
        nave = BitmapFactory.decodeResource(getResources(),R.drawable.nave);
        Display display = ((Activity) getContext()).getWindowManager().getDefaultDisplay();
        Point size = new Point();
        display.getSize(size);
        dWidth = size.x;
        dHeight = size.y;
        rectBackground = new Rect(0,0,dWidth, dHeight);
        rectGround = new Rect(0,dHeight - ground.getHeight(),dWidth, dHeight);
        handler = new Handler();

        runnable = new Runnable() {
            @Override
            public void run() {
                invalidate();
            }
        };

        colorTexto.setColor(Color.rgb(255, 165, 0));
        colorTexto.setTextSize(texto_tamanio);
        colorTexto.setTextAlign(Paint.Align.LEFT);
        colorTexto.setTypeface(ResourcesCompat.getFont(context,R.font.rubik_bubbles));
        salud.setColor(Color.GREEN);
        random = new Random();

        naveX = dWidth/2 - nave.getWidth()/2;
        naveY = dHeight - ground.getHeight() - nave.getHeight();
        enemigos = new ArrayList<>();
        explosiones = new ArrayList<>();

        for (int i = 0; i<3 ; i++){
            Enemigo enemigo = new Enemigo(context);
            enemigos.add(enemigo);
        }

    }

    @Override
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        canvas.drawBitmap(background, null, rectBackground, null);
        canvas.drawBitmap(ground,null,rectGround,null);
        canvas.drawBitmap(nave, naveX, naveY, null);
        for (int i = 0 ; i < enemigos.size(); i++){
            canvas.drawBitmap(enemigos.get(i).getEnemigo(enemigos.get(i).enemigoCuadro), enemigos.get(i).enemigoX, enemigos.get(i).enemigoY, null);
            enemigos.get(i).enemigoCuadro++;
            if (enemigos.get(i).enemigoCuadro>2){
                enemigos.get(i).enemigoCuadro = 0;
            }
            enemigos.get(i).enemigoY += enemigos.get(i).enemigoVelocidad;
            if (enemigos.get(i).enemigoY+enemigos.get(i).getEnemigoAlto() >= dHeight - ground.getHeight()){
                puntos += 10;
                Explosion explosion = new Explosion(context);
                explosion.explosionX = enemigos.get(i).enemigoX;
                explosion.explosionY = enemigos.get(i).enemigoY;
                explosiones.add(explosion);
                enemigos.get(i).reiniciarPosicion();
            }
        }

        for (int i = 0; i < enemigos.size(); i++){
            if (enemigos.get(i).enemigoX + enemigos.get(i).getEnemigoAncho() >= naveX
                    && enemigos.get(i).enemigoX <= naveX + nave.getWidth()
                    && enemigos.get(i).enemigoY + enemigos.get(i).getEnemigoAncho() >= naveY
                    && enemigos.get(i).enemigoY + enemigos.get(i).getEnemigoAncho() <= naveY + nave.getHeight()){
                vida --;
                enemigos.get(i).reiniciarPosicion();
                if (vida == 0){
                    Intent intent = new Intent(context, JuegoFinalizado.class);
                    intent.putExtra("puntos", puntos);
                    context.startActivity(intent);
                    ((Activity) context).finish();
                }
            }
        }

        for (int i = 0; i < explosiones.size(); i++){
            canvas.drawBitmap(explosiones.get(i).getExplosion(explosiones.get(i).explosionCuadro), explosiones.get(i).explosionX,
                    explosiones.get(i).explosionY, null);
            explosiones.get(i).explosionCuadro++;
            if (explosiones.get(i).explosionCuadro >3 ){
                explosiones.remove(i);
            }
        }

        if (vida == 2){
            salud.setColor(Color.YELLOW);
        }

        else if (vida == 1){
            salud.setColor(Color.RED);
        }

        canvas.drawRect(dWidth-200, 30, dWidth-200+60*vida,80,salud);
        canvas.drawText(""+ puntos, 20, texto_tamanio, colorTexto);
        handler.postDelayed(runnable, ActualizarMilisegundos);
    }

    @Override
    public boolean onTouchEvent(MotionEvent event) {
        float touchX = event.getX();
        float touchY = event.getY();
        if (touchY >= naveY){
            int accion = event.getAction();
            if (accion == MotionEvent.ACTION_DOWN){
                oldX = event.getX();
                oldNavex = naveX;
            }
            if (accion == MotionEvent.ACTION_MOVE){
                float cambio = oldX - touchX;
                float newNaveX = oldNavex - cambio;
                if (newNaveX <= 0)
                    naveX = 0;
                else if (newNaveX >= dWidth - nave.getWidth())
                    naveX = dWidth - nave.getWidth();
                else  naveX = newNaveX;
            }
        }

        return true;
    }
}
