package com.curso_simulaciones.minovenaapp.objetos_laboratorio;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.view.View;

public class Rueda {
    private float radio;
//    private float radio;
    private float posicionInicialX, posicionInicialY;
    private float posicionX, posicionY, posicionAngular;
    private int primerColor = Color.GREEN;
    private int segundoColor = Color.WHITE;
    private int tercerColor = Color.RED;
    private int cuartoColor = Color.BLACK;
    private int colorCirculosP = Color.WHITE;

    /**
     * Constructor por defecto
     * Rueda centrada en (0,0),
     * con posición angular 0,
     */
    public Rueda() {}

    /**
     * Constructor de Rueda centrada
     * en (posicionX,posicionY),
     * con posición angular cero
     */

    public Rueda(float posicionInicialX, float posicionInicialY, float radio) {
        this.posicionX = posicionInicialX;
        this.posicionY = posicionInicialY;
        this.radio = radio;

        this.posicionInicialX = posicionInicialX;
        this.posicionInicialY = posicionInicialY;


    }
    public void setColores(int primerColor, int segundoColor, int tercerColor,
                           int cuartoColor, int colorCirculosP){
        this.primerColor = primerColor;
        this.segundoColor = segundoColor;
        this.tercerColor = tercerColor;
        this.cuartoColor = cuartoColor;
        this.colorCirculosP = colorCirculosP;
    }

    /**
     * Modifica la posición (x,y) de la rueda
     *
     * @param desplazamientoX
     * @param desplazamientoY
     */
    public void moverRueda(float desplazamientoX, float desplazamientoY) {

        this.posicionX = this.posicionInicialX + desplazamientoX;
        this.posicionY = this.posicionInicialY + desplazamientoY;

    }
    /**
     * Modifica la posición angular en grados de la rueda
     *
     * @param posicionAngular
     */
    public void moverRueda(float posicionAngular) {
        this.posicionX = this.posicionInicialX;
        this.posicionY = this.posicionInicialY;

        this.posicionAngular = posicionAngular;
    }

    /**
     * Modifica la posición (x,y) y genera
     * una rotación alrededor del eje que pasa por (x,y)
     *
     * @param desplazamientoX
     * @param desplazamientoY
     * @param posicionAngular
     */

    public void moverRueda(float desplazamientoX, float desplazamientoY, float posicionAngular) {
        this.posicionX = this.posicionInicialX + desplazamientoX;
        this.posicionY = this.posicionInicialY + desplazamientoY;

        this.posicionAngular = posicionAngular;
    }
    public void dibujese(Canvas canvas) {
        canvas.save();
        //rotar
        canvas.rotate(posicionAngular, posicionX, posicionY);



        //configurando el pincel
        Paint pincel = new Paint();
        //evita efecto sierra
        pincel.setAntiAlias(true);


        //se define el largo para facilidad a la hora de realizar las otras
        //circunferencias

        float largo = radio * 2;

        //Crear la primera circunferencia
        pincel.setColor(primerColor);
        float radio1 = (float) (radio);
        canvas.drawCircle(posicionX, posicionY, radio1, pincel);

        //Crear la segunda circunferencia
        pincel.setColor(segundoColor);
        float radio2 = (float) (0.45 * largo);
        canvas.drawCircle(posicionX, posicionY, radio2, pincel);

        //Crear la tercera circunferencia
        pincel.setColor(tercerColor);
        float radio3 = (float) (0.4 * largo);
        canvas.drawCircle(posicionX, posicionY, radio3, pincel);

        //Crear la cuarta circunferencia
        pincel.setColor(cuartoColor);
        float radio4 = (float) (0.15 * largo);
        canvas.drawCircle(posicionX, posicionY, radio4, pincel);

        //for para la creacion de los circulos pequeños y su patron radial
        //parece como sí no estuvieran alineados 90° si no con una leve inclinación
        //también se intenta hacer el calculo para que los circulos queden tanjentes con
        //la otra circunferencia

        pincel.setColor(colorCirculosP);
        float radiop = (float) (0.175 * radio3);
        for (int i = 0; i <= 6; i++){
            float anguloRotacion = (-100 + 60f * i);
            canvas.rotate(anguloRotacion, posicionX, posicionY);
            canvas.drawCircle(posicionX+radio3- radiop -0.005f * largo,posicionY+ 0, radiop, pincel);
            canvas.rotate(-anguloRotacion, posicionX, posicionY);
        }
        //Dibujar el borde del circulo 3
        pincel.setColor(cuartoColor);
        pincel.setStyle(Paint.Style.STROKE);
        pincel.setStrokeWidth(0.01f * largo);
        canvas.drawCircle(posicionX, posicionY, radio3, pincel);

        //se restaura el canvas al estado incial
        //el que se garbó al principio de este método
        canvas.restore();


    }
}
