package com.curso_simulaciones.micuadragesimaapp.utilidades;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.View;

public class GaugeSimple extends View {

    private float distanciaYUn = -0.35f;
    private float distanciaYUn2 = 0.16f;

    private float minimo = -0;
    private float maximo = 100f;
    private float medida = 0;
    private String unidades = "UNIDADES";
    private int colorPrimerTercio = Color.rgb(200, 200, 0);
    private int colorSegundoTercio = Color.rgb(0, 180, 0);
    private int colorTercerTercio = Color.RED;
    private int colorLineas = Color.BLACK;
    private int colorFondo = Color.WHITE;
    private int colorTablerroDespliegue = Color.BLACK;
    private int colorNumerosDesplieggue = Color.WHITE;
    private int colorFranjaDinamica = Color.rgb(0, 0, 255);
    private int angPrimertercio = 100;
    private int angSegundoTercio = 100;
    private int angTercerTercio = 50;

    private float minimo2 = -30;
    private float maximo2 = 100f;
    private float medida2 = -30;
    private String unidades2 = "UNIDADES2";
    private int colorPrimerTercio2 = Color.rgb(200, 200, 0);
    private int colorSegundoTercio2 = Color.rgb(0, 180, 0);
    private int colorTercerTercio2 = Color.RED;
    private int colorLineas2 = Color.BLACK;
    private int colorFondo2 = Color.WHITE;
    private int colorTablerroDespliegue2 = Color.BLACK;
    private int colorNumerosDesplieggue2 = Color.WHITE;
    private int colorFranjaDinamica2 = Color.rgb(0, 0, 255);
    private int angPrimertercio2 = 100;
    private int angSegundoTercio2 = 100;
    private int angTercerTercio2 = 50;


    /**
     * Constructor de GaugeSimple
     */

    public GaugeSimple(Context context) {

        super(context);

        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.HONEYCOMB) {
            this.setLayerType(View.LAYER_TYPE_SOFTWARE, null);

        }

    }


    /**
     * Modifica el rango de medicion
     * desde minimo hasta maximo
     *
     * @param minimo
     * @param maximo
     */

    public void setRango(float minimo, float maximo) {

        this.minimo = minimo;
        this.maximo = maximo;

    }

    public void setRango2(float minimo, float maximo) {

        this.minimo2 = minimo;
        this.maximo2 = maximo;

    }


    /**
     * Modifica el valor medido
     *
     * @param medida
     */

    public void setMedida(float medida) {

        this.medida = medida;

    }

    public void setMedida2(float medida) {

        this.medida2 = medida;

    }


    /**
     * Regresa el valor medido
     *
     * @return medda
     */
    public float getMedida() {

        return medida;
    }


    /**
     * Modifica las unidades del instrumento virtual
     *
     * @param unidades
     */
    public void setUnidades(String unidades) {

        this.unidades = unidades;

    }

    public void setUnidades2(String unidades) {

        this.unidades2 = unidades;

    }


    /**
     * Modifica los colores de los sectores circulares
     *
     * @param colorPrimerTercio
     * @param colorSegundoTercio
     * @param colorTercerTercio
     */
    public void setColorSectores(int colorPrimerTercio, int colorSegundoTercio, int colorTercerTercio) {

        this.colorPrimerTercio = colorPrimerTercio;
        this.colorSegundoTercio = colorSegundoTercio;
        this.colorTercerTercio = colorTercerTercio;

    }

    public void setColorSectores2(int colorPrimerTercio, int colorSegundoTercio, int colorTercerTercio) {

        this.colorPrimerTercio2 = colorPrimerTercio;
        this.colorSegundoTercio2 = colorSegundoTercio;
        this.colorTercerTercio2 = colorTercerTercio;

    }

    /**
     * Modifica los angulos de los sectores circulares
     * Deben sumar 250 grados
     *
     * @param angPrimerTercio
     * @param angSegundoTercio
     * @param angTercerTercio
     */
    public void setAngulosSectores(int angPrimerTercio, int angSegundoTercio, int angTercerTercio) {
        this.angPrimertercio = angPrimerTercio;
        this.angSegundoTercio = angSegundoTercio;
        this.angTercerTercio = angTercerTercio;

    }

    public void setAngulosSectores2(int angPrimerTercio, int angSegundoTercio, int angTercerTercio) {
        this.angPrimertercio2 = angPrimerTercio;
        this.angSegundoTercio2 = angSegundoTercio;
        this.angTercerTercio2 = angTercerTercio;

    }

    public void setColorFranjaDinámica(int colorFranjaDinamica) {

        this.colorFranjaDinamica = colorFranjaDinamica;


    }

    public void setColorFranjaDinámica2(int colorFranjaDinamica) {

        this.colorFranjaDinamica2 = colorFranjaDinamica;


    }


    /**
     * Modifica el color de fondo del tacometro
     *
     * @param colorFondo
     */
    public void setColorFondoTacometro(int colorFondo) {

        this.colorFondo = colorFondo;


    }


    /**
     * Modifica el color de las lineas del tacometro
     *
     * @param color_lineas
     */
    public void setColorLineasTacometro(int color_lineas) {

        this.colorLineas = color_lineas;


    }

    /**
     * Modifica el color del tablero de despliegue
     *
     * @param colorTableroDespliegue
     */

    public void setColorTableroDespliegue(int colorTableroDespliegue) {

        this.colorTablerroDespliegue = colorTableroDespliegue;

    }


    /**
     * Modifica el color del numero que se despliega
     *
     * @param colorNumerosDesplieggue
     */

    public void setColorNumeroDespliegue(int colorNumerosDesplieggue) {

        this.colorNumerosDesplieggue = colorNumerosDesplieggue;

    }


    /**
     * @param canvas
     */

    //método para dibujar
    protected void onDraw(Canvas canvas) {
        super.onDraw(canvas);

        canvas.save();

        /*
         La vista tendra las mismas dimensiones de su
         contenedor
         */
        float ancho = this.getWidth();//ancho de la vista
        float alto = this.getHeight();//alto de la vista
        float largo = 0f;

        /*
          Se define la vairable larho como el 80%
          del menor valor entre al y largo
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

        RectF rect = new RectF(esquinaSuperiorIzquierdaX, esquinaSuperiorIzquierdaY,
                esquinaInferiorDerechaX, esquinaInferiorDerechaY);

        pincel.setStyle(Paint.Style.FILL);

       /*
        Partamos en tres segmentos de diferente color.
       */

        pincel.setColor(colorPrimerTercio);
        canvas.drawArc(rect, 145, angPrimertercio, true, pincel);
        pincel.setColor(colorSegundoTercio);
        canvas.drawArc(rect, 145 + angPrimertercio, angSegundoTercio, true, pincel);
        pincel.setColor(colorTercerTercio);
        canvas.drawArc(rect, 145 + angPrimertercio + angSegundoTercio, angTercerTercio, true, pincel);

        //franja dinámica
        float angulo_rotacion_medida = 235 + (250f / (maximo - minimo)) * (medida - minimo);
        float a = (float) 0.03 * largo;
        rect = new RectF(esquinaSuperiorIzquierdaX + a, esquinaSuperiorIzquierdaY + a,
                esquinaInferiorDerechaX - a, esquinaInferiorDerechaY - a);
        pincel.setColor(colorFranjaDinamica);
        canvas.drawArc(rect, 145, angulo_rotacion_medida - 235, true, pincel);


        float radio = (float) (0.45 * largo);
        pincel.setColor(colorFondo);
        canvas.drawCircle(0, 0, radio, pincel);
        pincel.setColor(colorLineas);
        pincel.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(0, 0, radio, pincel);
        pincel.setStrokeWidth(1f);
        canvas.drawCircle(0, 0, 0.5f * largo, pincel);

      /*
        Hacer las divisiones
      */

        pincel.setStrokeWidth(0.005f * largo);

       /*
         Divisiones grandes
         Se dibuja primero la división vertical.
         Luego se repite rotando de a 50 grados comenzando
         en 235 grados.
         Se aprovechará para marcar
       */

        float indent = (float) (0.2 * largo);
        float posicionY = (float) (0.5 * largo);

        for (int i = 0; i < 6; i = i + 1) {
            float anguloRotacion = 235 + 50 * i;
            canvas.rotate(anguloRotacion, 0, 0);
            canvas.drawLine(0, -posicionY, 0, -posicionY + indent, pincel);

            //marcas
            // Centrar números con las divisiones grandes
            int valorIncrementoMarcas = (int) ((maximo - minimo) / 5f);
            int valorMarca = (int) (minimo + valorIncrementoMarcas * i);
            String numero = "" + valorMarca;
            float anchoCadenaNumero = pincel.measureText(numero);
            float posicionXNumero = -0.5f * anchoCadenaNumero;
            float posicionYNumero = (float) (-posicionY + 1.2 * indent);
            //dibujar los números
            pincel.setStyle(Paint.Style.FILL);
            canvas.drawText(numero, posicionXNumero, posicionYNumero, pincel);
            canvas.rotate(-anguloRotacion, 0, 0);

        }


        /*
         Divisiones pequeñas
         Se dibuja primero la división vertical.
         Luego se repite rotando de a 10 grados comenzando
         en 235 grados.
         */
        pincel.setStyle(Paint.Style.STROKE);
        for (int i = 0; i < 26; i = i + 1) {

            float anguloRotacion = 235 + 10 * i;
            canvas.rotate(anguloRotacion, 0, 0);
            canvas.drawLine(0, -posicionY, 0, -posicionY + (float) (0.2 * indent), pincel);
            canvas.rotate(-anguloRotacion, 0, 0);

        }


        //unidades
        pincel.setStyle(Paint.Style.FILL);
        pincel.setColor(colorLineas);
        float anchoCadenaUnidades = pincel.measureText(unidades);
        canvas.drawText(unidades, -0.5f * anchoCadenaUnidades, distanciaYUn * largo, pincel);
        //pantallita de despliegue
        float anchoCadenaNumero = pincel.measureText("" + medida);
        RectF rect_1 = new RectF(-0.25f * largo, 0.05f * largo, -0.05f * largo, -0.05f * largo);
        pincel.setColor(colorTablerroDespliegue);
        canvas.drawRect(rect_1, pincel);
        pincel.setColor(colorNumerosDesplieggue);
        canvas.drawText("" + medida, -0.5f * anchoCadenaNumero - 0.15f * largo, 0.02f * largo, pincel);
        pincel.setColor(colorLineas);

        pincel.setTextSize(0.03f * largo);
        anchoCadenaUnidades = pincel.measureText(unidades);
        canvas.drawText("" + unidades, -0.5f * anchoCadenaUnidades - 0.15f * largo, -0.06f * largo, pincel);
        pincel.setTextSize(0.05f * largo);

        //pantallita de despliegue2
        float anchoCadenaNumero2 = pincel.measureText("" + medida2);
        RectF rect_12 = new RectF(0.25f * largo, 0.05f * largo, 0.05f * largo, -0.05f * largo);
        pincel.setColor(colorTablerroDespliegue2);
        canvas.drawRect(rect_12, pincel);
        pincel.setColor(colorNumerosDesplieggue2);
        canvas.drawText("" + medida2, -0.5f * anchoCadenaNumero2 + 0.15f * largo, 0.02f * largo, pincel);
        pincel.setColor(colorLineas);

        pincel.setTextSize(0.03f * largo);
        anchoCadenaUnidades = pincel.measureText(unidades2);
        canvas.drawText("" + unidades2, -0.5f * anchoCadenaUnidades + 0.15f * largo, -0.06f * largo, pincel);
        pincel.setTextSize(0.05f * largo);

        //franja amarilla transparente

        //Dibujar aguja
        pincel.setStrokeWidth(0.005f * largo);
        pincel.setColor(Color.RED);
        // float angulo_rotacion_medida = 235 + (250f / (maximo - minimo)) * (medida - minimo);
        canvas.rotate(angulo_rotacion_medida, 0, 0);
        canvas.drawLine(0, -posicionY, 0, 0, pincel);
        canvas.rotate(-angulo_rotacion_medida, 0, 0);
        pincel.setStyle(Paint.Style.FILL);
        canvas.drawCircle(0, 0, (float) (0.1 * indent), pincel);


        canvas.restore();

        canvas.translate(0.5f * ancho, 0.5f * alto + 0.8f*radio);


        Paint pincel2 = new Paint();
        //evita efecto sierra
        pincel2.setAntiAlias(true);
        //tamaño texto
        pincel2.setTextSize(0.05f * largo * 0.75f);
        //para mejor manejo de la métrica de texto
        pincel2.setLinearText(true);
        //para efectos de buen escalado de bitmaps
        pincel2.setFilterBitmap(true);
        //para buen manejo de gradientes de color
        pincel2.setDither(true);

        float esquinaSuperiorIzquierdaX2 = -0.25f * largo;
        float esquinaSuperiorIzquierdaY2 = -0.25f * largo;
        float esquinaInferiorDerechaX2 = 0.25f * largo;
        float esquinaInferiorDerechaY2 = 0.25f * largo;

        RectF react2 = new RectF(esquinaSuperiorIzquierdaX2, esquinaSuperiorIzquierdaY2,
                esquinaInferiorDerechaX2, esquinaInferiorDerechaY2);

        pincel2.setStyle(Paint.Style.FILL);

       /*
        Partamos en tres segmentos de diferente color.
       */

        pincel2.setColor(colorPrimerTercio2);
        canvas.drawArc(react2, 145, angPrimertercio2, true, pincel2);
        pincel2.setColor(colorSegundoTercio2);
        canvas.drawArc(react2, 145 + angPrimertercio2, angSegundoTercio2, true, pincel2);
        pincel2.setColor(colorTercerTercio2);
        canvas.drawArc(react2, 145 + angPrimertercio2 + angSegundoTercio2, angTercerTercio2, true, pincel2);

        //franja dinámica
        angulo_rotacion_medida = 235 + (250f / (maximo2 - minimo2)) * (medida2 - minimo2);
        a = (float) 0.03 * largo * 0.5f;
        react2 = new RectF(esquinaSuperiorIzquierdaX2 + a, esquinaSuperiorIzquierdaY2 + a,
                esquinaInferiorDerechaX2 - a, esquinaInferiorDerechaY2 - a);
        pincel2.setColor(colorFranjaDinamica2);
        canvas.drawArc(react2, 145, angulo_rotacion_medida - 235, true, pincel2);


        float radio2 = (float) (0.225 * largo);
        pincel2.setColor(colorFondo2);
        canvas.drawCircle(0, 0, radio2, pincel2);
        pincel2.setColor(colorLineas2);
        pincel2.setStyle(Paint.Style.STROKE);
        canvas.drawCircle(0, 0, radio2, pincel2);
        pincel2.setStrokeWidth(1f);
        canvas.drawCircle(0, 0, 0.25f * largo, pincel2);

      /*
        Hacer las divisiones
      */

        pincel2.setStrokeWidth(0.0025f * largo);

       /*
         Divisiones grandes
         Se dibuja primero la división vertical.
         Luego se repite rotando de a 50 grados comenzando
         en 235 grados.
         Se aprovechará para marcar
       */

        float indent2 = (float) (0.1 * largo);
        float posicionY2 = (float) (0.25 * largo);

        for (int i = 0; i < 6; i = i + 1) {
            float anguloRotacion = 235 + 50 * i;
            canvas.rotate(anguloRotacion, 0, 0);
            canvas.drawLine(0, -posicionY2, 0, -posicionY2 + indent2, pincel2);

            //marcas
            // Centrar números con las divisiones grandes
            int valorIncrementoMarcas = (int) ((maximo2 - minimo2) / 5f);
            int valorMarca = (int) (minimo2 + valorIncrementoMarcas * i);
            String numero = "" + valorMarca;
            anchoCadenaNumero2 = pincel2.measureText(numero);
            float posicionXNumero = -0.5f * anchoCadenaNumero2;
            float posicionYNumero = (float) (-posicionY2 + 1.3 * indent2);
            //dibujar los números
            pincel2.setStyle(Paint.Style.FILL);
            canvas.drawText(numero, posicionXNumero, posicionYNumero, pincel2);
            canvas.rotate(-anguloRotacion, 0, 0);

        }


        /*
         Divisiones pequeñas
         Se dibuja primero la división vertical.
         Luego se repite rotando de a 10 grados comenzando
         en 235 grados.
         */
        pincel2.setStyle(Paint.Style.STROKE);
        for (int i = 0; i < 26; i = i + 1) {

            float anguloRotacion = 235 + 10 * i;
            canvas.rotate(anguloRotacion, 0, 0);
            canvas.drawLine(0, -posicionY2, 0, -posicionY2 + (float) (0.2 * indent2), pincel2);
            canvas.rotate(-anguloRotacion, 0, 0);

        }

        //Dibujar aguja
        pincel2.setStrokeWidth(0.005f * largo);
        pincel2.setColor(Color.RED);
        angulo_rotacion_medida = 235 + (250f / (maximo2 - minimo2)) * (medida2 - minimo2);
        canvas.rotate(angulo_rotacion_medida, 0, 0);
        canvas.drawLine(0, -posicionY2, 0, 0, pincel2);
        canvas.rotate(-angulo_rotacion_medida, 0, 0);
        pincel2.setStyle(Paint.Style.FILL);
        canvas.drawCircle(0, 0, (float) (0.1 * indent2), pincel2);
        //unidades
        pincel2.setColor(colorLineas);
        pincel2.setTextSize(0.05f * largo);
        float anchoCadenaUnidades2 = pincel2.measureText(unidades2);
        canvas.drawText(unidades2, -0.5f * anchoCadenaUnidades2, distanciaYUn2 * largo, pincel2);


        //franja amarilla transparente


        canvas.restore();

        invalidate();//para animación

    }//fin onDraw

}

