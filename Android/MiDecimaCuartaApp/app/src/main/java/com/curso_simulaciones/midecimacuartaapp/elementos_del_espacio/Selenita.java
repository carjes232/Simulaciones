package com.curso_simulaciones.midecimacuartaapp.elementos_del_espacio;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;

public class Selenita extends Extraterrestre{
    private float largo=125f, ancho=93f;



    /**
     * Constructor por defecto
     * del Selenita con "centroide" en (0,0)
     */
    public Selenita() {
        super();

    }


    /**
     * Constructor del Selenita con "centroide"
     * en (posicionCentroideX,posicionCentroideY)
     * y diámetro igual a 2*radio
     */

    public Selenita(float posicionCentroideX, float posicionCentroideY) {
        super(posicionCentroideX, posicionCentroideY);
    }

    public void setTamano(float largo, float ancho){
        this.largo = largo;
        this.ancho = ancho;
    }




    //se implementó este método dque en su clase madre es abstracto
    public void dibujese(Canvas canvas, Paint pincel) {


        //grosor del pincel
        pincel.setStrokeWidth(2f);
        //color del pincel
        pincel.setColor(color);


        canvas.save();

        //magnificar
        canvas.scale(magnificacion,magnificacion,posicionCentroideX,posicionCentroideY);
        //rotar
        canvas.rotate(posicionAngularRotacionEjeXY,posicionEjeRotacionX,posicionEjeRotacionY);


        //dibujar rectangulo de la cara del Selenita

        pincel.setColor(color);
        RectF rect = new RectF(posicionCentroideX-ancho*0.5f,posicionCentroideY+largo*0.5f,posicionCentroideX+ancho*0.5f,posicionCentroideY-largo*0.5f);
        canvas.drawRect(rect,pincel);


        //dibujar los ojitos del Selenita
        float separacionx=0.18f*largo;
        float separaciony=0.24f*largo;
        float posicionOjoCentroIzquierdoX=posicionCentroideX-separacionx;
        float posicionOjoCentroIzquierdoY=posicionCentroideY-separaciony;
        float posicionOjoCentroDerechoX=posicionCentroideX+separacionx;
        float posicionOjoCentroDerechoY=posicionCentroideY-separaciony;
        float altoOjo= 0.09f*largo;
        float anchoOjo=0.19f*largo;
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(Color.WHITE);

        float xs_izquierda=posicionOjoCentroIzquierdoX-0.5f*anchoOjo;
        float ys_izquierda=posicionOjoCentroIzquierdoY-0.5f*altoOjo;
        float xi_derecha=posicionOjoCentroIzquierdoX+0.5f*anchoOjo;
        float yi_derecha=posicionOjoCentroIzquierdoY+0.5f*altoOjo;
        canvas.drawRect(xs_izquierda,ys_izquierda,xi_derecha,yi_derecha,pincel);

        xs_izquierda=posicionOjoCentroDerechoX-0.5f*anchoOjo;
        ys_izquierda=posicionOjoCentroDerechoY-0.5f*altoOjo;
        xi_derecha=posicionOjoCentroDerechoX+0.5f*anchoOjo;
        yi_derecha=posicionOjoCentroDerechoY+0.5f*altoOjo;
        canvas.drawRect(xs_izquierda,ys_izquierda,xi_derecha,yi_derecha,pincel);



        //dibujar la boquita del Selenita
        float altoBoca= 0.025f*largo;
        float anchoBoca=0.45f*largo;
        pincel.setColor(Color.WHITE);
        float descenso=0.25f*largo;
        float posicionBocaCentroX=posicionCentroideX;
        float posicionBocaCentroY=posicionCentroideY+descenso;
        xs_izquierda=posicionBocaCentroX-0.5f*anchoBoca;
        ys_izquierda=posicionBocaCentroY-0.5f*altoBoca;
        xi_derecha=posicionBocaCentroX+0.5f*anchoBoca;
        yi_derecha=posicionBocaCentroY+0.5f*altoBoca;
        canvas.drawRect(xs_izquierda,ys_izquierda,xi_derecha,yi_derecha,pincel);

        //dibujar las caracteristica adicionales

        //circulos
        pincel.setColor(color);
        canvas.drawCircle(posicionCentroideX-ancho*0.5f, posicionCentroideY+largo*0.5f*1.07f, largo*0.075f, pincel);
        canvas.drawCircle(posicionCentroideX+ancho*0.5f, posicionCentroideY+largo*0.5f*1.07f, largo*0.075f, pincel);
        //rectangulo cabeza
        canvas.drawRect(posicionCentroideX-0.025f*largo,posicionCentroideY-largo*0.5f,posicionCentroideX+0.025f*largo,posicionCentroideY-largo*0.5f*1.5f,pincel);


        //dibujar la nariz del extraterrestre
        pincel.setColor(Color.BLACK);
        pincel.setStyle(Paint.Style.FILL);
        canvas.drawCircle(posicionCentroideX, posicionCentroideY, largo*0.075f, pincel);



        //regresa la rotación
        canvas.restore();


    }
}
