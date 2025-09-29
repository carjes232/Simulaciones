package com.curso_simulaciones.midecimacuartaapp.elementos_del_espacio;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;

public class EstrellaFija extends ObjetoEspacial{
    protected float posicionReferenciaX, posicionReferenciaY, r;
    protected int color = Color.RED;



    /**
     * Constructor por defecto
     * de la EstrellaFija con "centro" en (0,0)
     * r = 0
     */
    public EstrellaFija() {
        super();

    }


    /**
     * Constructor del marciano con "centroide"
     * en (posicionCentroideX,posicionCentroideY)
     * y diámetro igual a 2*radio
     */

    public EstrellaFija(float posicionReferenciaX, float posicionReferenciaY, float r) {
        this.posicionReferenciaX = posicionReferenciaX;
        this.posicionReferenciaY = posicionReferenciaY;
        this.r = r;
    }

    public void setColor(int color) {
        this.color = color;
    }

    //se implementó este método dque en su clase madre es abstracto
    public void dibujese(Canvas canvas, Paint pincel) {

        //estilo del pindel
        pincel.setStyle(Paint.Style.FILL);
        //grosor del pincel
        pincel.setStrokeWidth(2f);
        //color del pincel
        pincel.setColor(color);


        Path path = new Path();


        canvas.save();
        path.reset();




        canvas.translate(posicionReferenciaX,posicionReferenciaY);


        // top left
        path.moveTo( r * 0.5f, r * 0.84f);
        // top right
        path.lineTo( r * 1.5f, r * 0.84f);
        // bottom left
        path.lineTo(r * 0.68f, r * 1.45f);
        // top tip
        path.lineTo(r * 1.0f, r * 0.5f);
        // bottom right
        path.lineTo( r * 1.32f, r * 1.45f);
        // top left
        path.lineTo(r * 0.5f, r * 0.84f);

        path.close();
        canvas.drawPath(path, pincel);




        //regresa la rotación
        canvas.restore();


    }
}
