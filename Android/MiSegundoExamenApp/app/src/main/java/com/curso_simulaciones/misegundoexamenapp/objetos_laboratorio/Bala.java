package com.curso_simulaciones.misegundoexamenapp.objetos_laboratorio;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;

import com.curso_simulaciones.misegundoexamenapp.vista.CR;

public class Bala {
    private float largoBara;
    private float anchoBara;
    private float radioExt = CR.pcApxL(17);
    private float radio;
    private float radioInt;
    private float posicionInicialX, posicionInicialY;
    private float posicionX, posicionY, posicionAngular;
    private int colorBarra = Color.BLACK;
    private int colorPrimarioPe = Color.RED;
    private int colorSegundarioPe = Color.GREEN;
    private int colorCirculoInt = Color.rgb(250, 150, 50);
    private int colorBack = Color.WHITE;


    /**
     * Constructor por defecto
     * Bala centrada en (0,0),
     * con posición angular 0,
     */
    public Bala() {}

    /**
     * Constructor de Bala centrada
     * en (posicionX,posicionY),
     * con posición angular cero
     */
    public Bala(float posicionInicialX, float posicionInicialY, float radio) {
        this.posicionX = posicionInicialX;
        this.posicionY = posicionInicialY;
        this.radio = radio;

        this.posicionInicialX = posicionInicialX;
        this.posicionInicialY = posicionInicialY;
    }

    public Bala(float posicionInicialX, float posicionInicialY, float largoBara,
                 float anchoBara, float radioExt, float radioInt) {
        this.posicionX = posicionInicialX;
        this.posicionY = posicionInicialY;
        this.largoBara = largoBara;
        this.anchoBara = anchoBara;
        this.radioExt = radioExt;
        this.radioInt = radioInt;

        this.posicionInicialX = posicionInicialX;
        this.posicionInicialY = posicionInicialY;


    }

    public void setColores(int colorBarra, int colorPrimarioPe, int colorSegundarioPe,
                           int colorCirculoInt, int colorBack){
        this.colorBarra = colorBarra;
        this.colorPrimarioPe = colorPrimarioPe;
        this.colorSegundarioPe = colorSegundarioPe;
        this.colorCirculoInt = colorCirculoInt;
        this.colorBack = colorBack;
    }

    /**
     * Modifica la posición (x,y) de la bala
     *
     * @param desplazamientoX
     * @param desplazamientoY
     */
    public void moverBala(float desplazamientoX, float desplazamientoY) {

        this.posicionX = this.posicionInicialX + desplazamientoX;
        this.posicionY = this.posicionInicialY + desplazamientoY;

    }
    /**
     * Modifica la posición angular en grados de la bala
     *
     * @param posicionAngular
     */
    public void moverBala(float posicionAngular) {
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

    public void moverBala(float desplazamientoX, float desplazamientoY, float posicionAngular) {
        this.posicionX = this.posicionInicialX + desplazamientoX;
        this.posicionY = this.posicionInicialY + desplazamientoY;

        this.posicionAngular = posicionAngular;
    }

    public void dibujese(Canvas canvas) {
        canvas.save();
        //rotar
        canvas.rotate(posicionAngular, posicionX, posicionY);

        //configurando el pincel
        Paint pincelS = new Paint();
        Paint pincelF = new Paint();
        //evita efecto sierra
        pincelS.setAntiAlias(true);

        //Primero se dibujara las circunferencias
        pincelS.setStyle(Paint.Style.STROKE);
        pincelS.setStrokeWidth(anchoBara);
        pincelS.setColor(colorBarra);
        canvas.drawLine(posicionX, posicionY, posicionX + largoBara/2, posicionY, pincelS);
        canvas.drawLine(posicionX, posicionY, posicionX - largoBara/2, posicionY, pincelS);

        //Circunferencia exterior
        pincelF.setColor(colorBack);
        pincelF.setStyle(Paint.Style.FILL);
        canvas.drawCircle(posicionX + largoBara/2, posicionY, radioExt, pincelF);

        pincelS.setStrokeWidth(anchoBara/2);
        pincelS.setColor(colorBarra);
        canvas.drawCircle(posicionX + largoBara/2, posicionY, radioExt, pincelS);

        pincelF.setColor(colorBack);
        pincelF.setStyle(Paint.Style.FILL);
        canvas.drawCircle(posicionX - largoBara/2, posicionY, radioExt, pincelF);

        pincelS.setStrokeWidth(anchoBara/2);
        pincelS.setColor(colorBarra);
        canvas.drawCircle(posicionX - largoBara/2, posicionY, radioExt, pincelS);

        //dibujo circulos intermedios

        pincelF.setColor(colorCirculoInt);
        canvas.drawCircle(posicionX - largoBara/2, posicionY, radioInt, pincelF);

        pincelS.setStrokeWidth(anchoBara/5);
        canvas.drawCircle(posicionX - largoBara/2, posicionY, radioInt, pincelS);

        pincelF.setColor(colorCirculoInt);
        canvas.drawCircle(posicionX + largoBara/2, posicionY, radioInt, pincelF);

        pincelS.setStrokeWidth(anchoBara/5);
        canvas.drawCircle(posicionX + largoBara/2, posicionY, radioInt, pincelS);

        //circulo de union(?)

        pincelF.setColor(colorBarra);
        canvas.drawCircle(posicionX - largoBara/2, posicionY, (float) (anchoBara*0.8), pincelF);
        canvas.drawCircle(posicionX + largoBara/2, posicionY, (float) (anchoBara*0.8), pincelF);

        //circulos pequeños.
        float radiop = (float) (((radioExt - radioInt)/2)*0.85);
        for (int i = 0; i <= 8; i++){
            if(i%2==0){
                pincelF.setColor(colorPrimarioPe);
            }else {
                pincelF.setColor(colorSegundarioPe);
            }
            float anguloRotacion = (-100 + 45f * i);
            canvas.rotate(anguloRotacion, posicionX+ largoBara/2 , posicionY);
            canvas.drawCircle((float) (radiop*1.1 + radioInt + posicionX+ largoBara/2),posicionY, radiop, pincelF);
            canvas.rotate(-anguloRotacion, posicionX+ largoBara/2, posicionY);
        }
        for (int i = 0; i <= 8; i++){
            if(i%2==0){
                pincelF.setColor(colorPrimarioPe);
            }else {
                pincelF.setColor(colorSegundarioPe);
            }
            float anguloRotacion = (-100 + 45f * i);
            canvas.rotate(anguloRotacion, posicionX- largoBara/2 , posicionY);
            canvas.drawCircle((float) (radiop*1.1 + radioInt + posicionX- largoBara/2),posicionY, radiop, pincelF);
            canvas.rotate(-anguloRotacion, posicionX- largoBara/2, posicionY);
        }

        canvas.restore();



    }
}

