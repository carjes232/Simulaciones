package com.curso_simulaciones.midecimacuartaapp.elementos_del_espacio;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.shapes.OvalShape;
import android.graphics.drawable.ShapeDrawable;

public class Venusiano extends Extraterrestre{
    private float radio=50f;

    /**
     * Constructor por defecto
     * del Venusiano con "centroide" en (0,0)
     */
    public Venusiano() {
        super();

    }


    /**
     * Constructor del Venusiano con "centroide"
     * en (posicionCentroideX,posicionCentroideY)
     * y diámetro igual a 2*radio
     */

    public Venusiano(float posicionCentroideX, float posicionCentroideY) {
        super(posicionCentroideX, posicionCentroideY);

    }

    public void setRadio(float radio) {
        this.radio = radio;
    }

    //se implementó este método dque en su clase madre es abstracto
    public void dibujese(Canvas canvas, Paint pincel) {

        //estilo del pindel
        pincel.setStyle(Paint.Style.STROKE);
        //grosor del pincel
        pincel.setStrokeWidth(2f);
        //color del pincel
        pincel.setColor(color);


        canvas.save();

        //magnificar
        canvas.scale(magnificacion,magnificacion,posicionCentroideX,posicionCentroideY);
        //rotar
        canvas.rotate(posicionAngularRotacionEjeXY,posicionEjeRotacionX,posicionEjeRotacionY);
        //dibujar círculo de la cara del Venusiano

        pincel.setStyle(Paint.Style.FILL);
        canvas.drawCircle(posicionCentroideX, posicionCentroideY, radio, pincel);
        pincel.setColor(Color.BLACK);
        //dibujar circunferencia de la cara del Venusiano
        pincel.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(posicionCentroideX, posicionCentroideY, radio, pincel);


        //dibujar los ojitos del Venusiano
        float separacion=0.3f*radio;
        float posicionOjoCentroIzquierdoX=posicionCentroideX-separacion;
        float posicionOjoCentroIzquierdoY=posicionCentroideY-separacion;
        float posicionOjoCentroDerechoX=posicionCentroideX+separacion;
        float posicionOjoCentroDerechoY=posicionCentroideY-separacion;
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(Color.WHITE);
        canvas.drawCircle(posicionOjoCentroIzquierdoX, posicionOjoCentroIzquierdoY, 0.2f*radio, pincel);
        canvas.drawCircle(posicionOjoCentroDerechoX, posicionOjoCentroDerechoY, 0.2f*radio, pincel);
        //dibujar la pupila de los ojitos
        pincel.setColor(color);
        canvas.drawCircle(posicionOjoCentroIzquierdoX, posicionOjoCentroIzquierdoY, 0.1f*radio, pincel);
        canvas.drawCircle(posicionOjoCentroDerechoX, posicionOjoCentroDerechoY, 0.1f*radio, pincel);

        //dibujar la boquita del Venusiano
        float altoBoca= 0.1f*radio;
        float anchoBoca=0.5f*radio;
        pincel.setColor(Color.WHITE);
        float descenso=0.3f*radio;
        float posicionBocaCentroX=posicionCentroideX;
        float posicionBocaCentroY=posicionCentroideY+descenso;
        float xs_izquierda=posicionBocaCentroX-0.5f*anchoBoca;
        float ys_izquierda=posicionBocaCentroY-0.5f*altoBoca;
        float xi_derecha=posicionBocaCentroX+0.5f*anchoBoca;
        float yi_derecha=posicionBocaCentroY+0.5f*altoBoca;
        canvas.drawRect(xs_izquierda,ys_izquierda,xi_derecha,yi_derecha,pincel);




        //dibujar la nariz del extraterrestre
        pincel.setColor(Color.BLACK);
        pincel.setStyle(Paint.Style.FILL);
        canvas.drawCircle(posicionCentroideX, posicionCentroideY, (float) (radio*0.05), pincel);

        pincel.setColor(color);
        RectF rect = new RectF(posicionCentroideX-radio*0.8f,posicionCentroideY-radio*1.3f,posicionCentroideX+radio*0.8f,posicionCentroideY-radio*0.7f);
        canvas.drawOval(rect,pincel);



        //regresa la rotación
        canvas.restore();


    }
}
