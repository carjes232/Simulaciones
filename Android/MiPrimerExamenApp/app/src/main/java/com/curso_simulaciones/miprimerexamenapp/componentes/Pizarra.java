package com.curso_simulaciones.miprimerexamenapp.componentes;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class Pizarra extends View {
    private float largo;
    private int primerColor = Color.GREEN;
    private int segundoColor = Color.WHITE;
    private int tercerColor = Color.RED;
    private int cuartoColor = Color.BLACK;
    private int colorCirculosP = Color.WHITE;


    /**
     * Constructor de Pizarra
     */
    public Pizarra(Context context) {

        super(context);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.HONEYCOMB) {
            this.setLayerType(View.LAYER_TYPE_SOFTWARE, null);
        }
    }

    //método para dibujar
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        /*
        se graba el estado actual del canvas
        para al final restaurarlo
        */
        canvas.save();


         /*
         La vista tendra las mismas dimensiones de su
         contenedor
         */
        float ancho = this.getWidth();//ancho de la vista
        float alto = this.getHeight();//alto de la vista

        /*
         Se define la variable largo como el 80%
         del menor valor entre alto y largo del
         contenedor
         */

        if (ancho > alto) {

            largo = 0.8f * alto;

        } else {

            largo = 0.8f * ancho;


        }

        /*
          se hace tralación del (0,0) al centro
          del contenedor
        */
        canvas.translate(0.5f * ancho, 0.5f * alto);

        //configurando el pincel
        Paint pincel = new Paint();
        //evita efecto sierra
        pincel.setAntiAlias(true);
        //tamaño texto
        pincel.setTextSize(0.05f * largo);
        //para mejor manejo de la métrica de texto
        pincel.setLinearText(true);
        //para efectos de buen escalado de bitmaps
        pincel.setFilterBitmap(true);
        //para buen manejo de gradientes de color
        pincel.setDither(true);

        //Crear la primera circunferencia
        pincel.setColor(primerColor);
        float radio1 = (float) (0.5 * largo);
        canvas.drawCircle(0, 0, radio1, pincel);

        //Crear la segunda circunferencia
        pincel.setColor(segundoColor);
        float radio2 = (float) (0.45 * largo);
        canvas.drawCircle(0, 0, radio2, pincel);

        //Crear la tercera circunferencia
        pincel.setColor(tercerColor);
        float radio3 = (float) (0.4 * largo);
        canvas.drawCircle(0, 0, radio3, pincel);

        //Crear la cuarta circunferencia
        pincel.setColor(cuartoColor);
        float radio4 = (float) (0.15 * largo);
        canvas.drawCircle(0, 0, radio4, pincel);

        //for para la creacion de los circulos pequeños y su patron radial
        //parece como sí no estuvieran alineados 90° si no con una leve inclinación
        //también se intenta hacer el calculo para que los circulos queden tanjentes con
        //la otra circunferencia

        pincel.setColor(colorCirculosP);
        float radiop = (float) (0.175 * radio3);
        for (int i = 0; i <= 6; i++){
            float anguloRotacion = (-100 + 60f * i);
            canvas.rotate(anguloRotacion, 0, 0);
            canvas.drawCircle(radio3- radiop -0.005f * largo, 0, radiop, pincel);
            canvas.rotate(-anguloRotacion, 0, 0);
        }
        //Dibujar el borde del circulo 3
        pincel.setColor(cuartoColor);
        pincel.setStyle(Paint.Style.STROKE);
        pincel.setStrokeWidth(0.01f * largo);
        canvas.drawCircle(0, 0, radio3, pincel);
        //se restaura el canvas al estado incial
        //el que se garbó al principio de este método
        canvas.restore();


    }
}
