package com.curso_simulaciones.miquintaapp.componentes;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

public class GaugeSimple extends View {

    private float largo;
    private float minimo = 0;
    private float maximo = 100f;
    private int medida = 40;//tomar como medida inicial
    private String unidades = "UNIDADES";
    private int colorPrimeraParte= Color.CYAN;
    private int colorSegundaParte = Color.WHITE;
    private int colorLineas = Color.WHITE;
    private int colorFondo = Color.BLACK;
    private int colorNumerosDesplieggue = Color.WHITE;
    private int colorSegundoCirculo = Color.DKGRAY;
    private int colorPrimerCirculo = Color.LTGRAY;


    /**
     * Constructor de GaugeSimple
     */
    public GaugeSimple(Context context) {

        super(context);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.HONEYCOMB) {
            this.setLayerType(View.LAYER_TYPE_SOFTWARE, null);

        }
    }


    public void setRango(float minimo, float maximo) {

        this.minimo = minimo;
        this.maximo = maximo;

    }



    public void setMedida(int medida) {

        this.medida = medida;

    }



    public float getMedida() {

        return medida;
    }



    public void setUnidades(String unidades) {

        this.unidades = unidades;

    }



    public void setColorSectores(int colorPrimeraParte, int colorSegundaParte) {

        this.colorPrimeraParte = colorPrimeraParte;
        this.colorSegundaParte = colorSegundaParte;

    }



    public void setColorFondoTacometro(int colorFondo) {

        this.colorFondo = colorFondo;


    }

    public void setColorCirculoExteriores(int colorPrimerCirculo, int colorSegundoCirculo) {

        this.colorPrimerCirculo = colorPrimerCirculo;
        this.colorSegundoCirculo = colorSegundoCirculo;


    }



    public void setColorLineasTacometro(int color_lineas) {

        this.colorLineas = color_lineas;


    }



    public void setColorNumeroDespliegue(int colorNumerosDesplieggue) {

        this.colorNumerosDesplieggue = colorNumerosDesplieggue;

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


        float esquinaSuperiorIzquierdaX = -0.5f * largo;
        float esquinaSuperiorIzquierdaY = -0.5f * largo;
        float esquinaInferiorDerechaX = 0.5f * largo;
        float esquinaInferiorDerechaY = 0.5f * largo;

        //hallar el punto en que se esta midiendo para hacer el cambio de color en ese pnto
        float angulo_rotacion_medida = 270 + (270f / (maximo - minimo)) * (medida - minimo);
        RectF rect = new RectF(esquinaSuperiorIzquierdaX, esquinaSuperiorIzquierdaY,
                esquinaInferiorDerechaX, esquinaInferiorDerechaY);


        pincel.setColor(colorPrimeraParte);
        pincel.setStyle(Paint.Style.STROKE);
        pincel.setStrokeWidth(5f);

        canvas.drawArc(rect, 180, angulo_rotacion_medida-270, false, pincel);
        pincel.setColor(colorSegundaParte);
        canvas.drawArc(rect, 180+angulo_rotacion_medida-270, 270-(angulo_rotacion_medida-270), false, pincel);

        float indent = (float) (0.02 * largo);
        float posicionY = (float) (0.5 * largo);


        /*
         dibujar el tacometro sin la aguja
        */
        //aqui empieza el dibujo
        float radio = (float) (0.45 * largo);
        pincel.setColor(colorFondo);
        canvas.drawCircle(0, 0, radio, pincel);
        pincel.setColor(colorLineas);
        pincel.setStyle(Paint.Style.STROKE);
        pincel.setColor(colorSegundoCirculo);
        pincel.setStrokeWidth(4f);
        canvas.drawCircle(0, 0, 0.55f * largo, pincel);
        pincel.setColor(colorPrimerCirculo);
        pincel.setStrokeWidth(5f);
        canvas.drawCircle(0, 0, 0.6f * largo, pincel);


        //grosor de las líneas

        pincel.setStrokeWidth(0.01f * largo);

        int cambioDeColor = (int) (medida/(maximo / 12f) + 1);

        for (int i = 0; i < 13; i = i + 1) {
            float anguloRotacion = (270 + 22.5f * i);
            if (i < cambioDeColor) {
                pincel.setColor(colorPrimeraParte);
            } else{
                pincel.setColor(colorSegundaParte);
            }
            canvas.rotate(anguloRotacion, 0, 0);
            canvas.drawLine(0, -posicionY, 0, -posicionY + indent, pincel);
            //marcas
            // Centrar números con las divisiones grandes
            float valorIncrementoMarcas = (float) ((maximo - minimo) / 12f);
            int valorMarca = (int) (minimo + valorIncrementoMarcas * i);
            String numero = "" + valorMarca;

            canvas.rotate(-anguloRotacion, 0, 0);
            //dibujar los números
            pincel.setStyle(Paint.Style.FILL);
            float anchoCadenaNumero = pincel.measureText(numero);

            float r = (float) (-0.32*ancho);
            canvas.translate(-0.04f * largo, +0.01f * largo);
            float posicionXNumero = (float) (r * Math.cos(Math.toRadians((float)(22.5f * i))));
            float posicionYNumero = (float) (r * Math.sin(Math.toRadians((float)( 22.5f * i))));
            canvas.drawText(numero, posicionXNumero, posicionYNumero, pincel);
            canvas.translate(+0.04f * largo, -0.01f * largo);
        }

        pincel.setStyle(Paint.Style.STROKE);
        pincel.setStrokeWidth(0.005f * largo);
        for (int i = 0; i < 12; i = i + 1) {
            float valorIncrementoMarcas = (float) ((maximo - minimo) / 12f);
            if (medida >= valorIncrementoMarcas*(0.5f+i)) {
                pincel.setColor(colorPrimeraParte);

            } else {
                pincel.setColor(colorSegundaParte);
            }
            float anguloRotacion = 270 + 11.25f + 22.5f * i;
            canvas.rotate(anguloRotacion, 0, 0);
            canvas.drawLine(0, -posicionY, 0, -posicionY + (float) (0.5 * indent), pincel);
            canvas.rotate(-anguloRotacion, 0, 0);
        }
        //aqui termina dibujo del tacometro sin aguja



        /*
        dibujar la aguja
        */
        //aqui empieza dibujo de la aguja
        //calcular angulo para ubicar la aguja de acuerdo al valor medido
        //Dibujar aguja
        pincel.setStrokeWidth(0.012f * largo);
        pincel.setColor(Color.RED);
        canvas.rotate(angulo_rotacion_medida, 0, 0);
        canvas.drawLine(0, -posicionY, 0, 70f, pincel);
        canvas.rotate(-angulo_rotacion_medida, 0, 0);
        pincel.setColor(colorLineas);
        canvas.drawCircle(0, 0, (float) (2 * indent), pincel);
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(colorFondo);
        canvas.drawCircle(0, 0, (float) (2 * indent), pincel);
        //aquí termina dibujo de la aguja

        //Dibujar las unidades

        pincel.setColor(colorLineas);
        float anchoCadenaUnidades = pincel.measureText(unidades);
        canvas.drawText(unidades, -0.5f * anchoCadenaUnidades, -0.12f * largo, pincel);
        //aqui termina dibujo de las unidades

        //aqui empieza deibujopantallita de despliegue
        float anchoCadenaNumero = pincel.measureText("" + medida);
        pincel.setColor(colorNumerosDesplieggue);
        pincel.setTextSize(largo*0.15f);
        canvas.drawText("" + medida, -4.5f * anchoCadenaNumero, 0.25f * largo, pincel);
        //aqui termina dibujo pantallita de despliegue


        //se restaura el canvas al estado incial
        //el que se garbó al principio de este método
        canvas.restore();

        //para efectos de animación
        invalidate();

    }//fin onDraw


}


