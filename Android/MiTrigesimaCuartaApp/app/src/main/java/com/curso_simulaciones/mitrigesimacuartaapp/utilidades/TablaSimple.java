package com.curso_simulaciones.mitrigesimacuartaapp.utilidades;

import android.content.Context;
import android.graphics.Color;
import android.util.TypedValue;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import com.curso_simulaciones.mitrigesimacuartaapp.datos.AlmacenDatosRAM;

public class TablaSimple extends LinearLayout {

    private ScrollView panelScroll;
    private TableLayout table;
    private int tamanoLetraResolucionIncluida;
    private int dimensionReferencia;
    private Context context;
    private int contador = -1;
    private String etiqueta1="1";
    private String etiqueta2="2";
    private String etiqueta3="3";
    private String etiqueta4="4";
    private String etiqueta5="5";
    private float x,y,z,w,k;
    private int colorColumna1= Color.YELLOW;
    private int colorColumna2=Color.BLUE;
    private int colorColumna3=Color.RED;
    private int colorColumna4=Color.BLUE;
    private int colorColumna5=Color.RED;
    private int colorColumna6=Color.BLUE;
    // private int n=0;


    /**
     * Cosntructor de TablaSimple
     * @param context
     */
    public TablaSimple(Context context) {
        super(context);
        this.context=context;

        gestionarResolucion();



        this.setLayoutParams(new LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT));

        gui();

    }


    private void gestionarResolucion(){

        /*
        El alto en la actividad principal (PORTRAI)
        corresponde al ancho aquí (LANSCAPE
        */
        dimensionReferencia = (int)(0.4f* AlmacenDatosRAM.alto);

        tamanoLetraResolucionIncluida = (int)(0.6* AlmacenDatosRAM.tamanoLetraResolucionIncluida);


    }//fin método gestionarResolucion()


    private void gui(){

        panelScroll = new ScrollView(context);
        table=new TableLayout(context);

        LinearLayout linearLayoutPrincipal = new LinearLayout(context);
        linearLayoutPrincipal.setOrientation(LinearLayout.VERTICAL);
        linearLayoutPrincipal.setBackgroundColor(Color.BLACK);

        LinearLayout.LayoutParams parametroPegado = new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT,LayoutParams.MATCH_PARENT);

        panelScroll.addView(table);
        linearLayoutPrincipal.addView(panelScroll);

        this.addView(linearLayoutPrincipal, parametroPegado);


    }

    /**
     * Modifica las etiquetas de las columnas
     * @param etiquetaX
     * @param etiquetaY
     */
    public void setEtiquetaColumnas(String etiquetaX, String etiquetaY, String etiquetaZ,
                                    String etiquetaW, String etiquetaK){

        this.etiqueta1=etiquetaX;
        this.etiqueta2=etiquetaY;
        this.etiqueta3=etiquetaZ;
        this.etiqueta4=etiquetaW;
        this.etiqueta5=etiquetaK;


    }

    /**
     * Envía los datos a la tabla
     * @param x
     * @param y
     */
    public void enviarDatos(float x, float y, float z, float w, float k){

        this.x=x;
        this.y=y;
        this.z = z;
        this.w = w;
        this.k = k;
        contador=contador+1;
        incrementarFila();

    }


    /**
     * Borra los datos enviados a la tabla
     */
    public void borrar(){
        removerFilas();
    }

    /**
     * Modifica los colores de las columnas
     * @param colorColumna1
     * @param colorColumna2
     * @param colorColumna3
     */
    public void setColorColumnas(int colorColumna1, int colorColumna2,int colorColumna3,
                                 int colorColumna4, int colorColumna5, int colorColumna6){

        this.colorColumna1=colorColumna1;
        this.colorColumna2=colorColumna2;
        this.colorColumna3=colorColumna3;
        this.colorColumna4=colorColumna4;
        this.colorColumna5=colorColumna5;
        this.colorColumna6=colorColumna6;


    }


    private void incrementarFila() {

        //crear nueva TableRow
        TableRow fila = new TableRow(context);

        TableRow.LayoutParams layoutTexto = new TableRow.LayoutParams((int)(0.1667*dimensionReferencia), TableRow.LayoutParams.WRAP_CONTENT);


        //columna uno
        TextView textNumeroDato = new TextView(context);
        textNumeroDato.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        textNumeroDato.setLayoutParams(layoutTexto);

        if(contador==0){

            textNumeroDato.setText("# de DATO");

        } else {

            textNumeroDato.setText("DATO " + contador);
        }

        //columna 2
        textNumeroDato.setTextSize(tamanoLetraResolucionIncluida);
        textNumeroDato.setTextColor(colorColumna1);
        textNumeroDato.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView textValorX = new TextView(context);
        textValorX.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        textValorX.setLayoutParams(layoutTexto);

        if(contador==0)
        {
            textValorX.setText(etiqueta1);

        }  else {

            textValorX.setText("" + x);

        }

        //columna 3
        textValorX.setTextSize(tamanoLetraResolucionIncluida);
        textValorX.setTextColor(colorColumna2);
        textValorX.setGravity(Gravity.CENTER_HORIZONTAL);


        TextView textValorY = new TextView(context);
        textValorY.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        textValorY.setLayoutParams(layoutTexto);

        if(contador==0)
        {
            textValorY.setText(etiqueta2);

        } else {

            textValorY.setText("" + y);

        }

        //columna 4
        textNumeroDato.setTextSize(tamanoLetraResolucionIncluida);
        textNumeroDato.setTextColor(colorColumna3);
        textNumeroDato.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView textValorZ = new TextView(context);
        textValorZ.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        textValorZ.setLayoutParams(layoutTexto);

        if(contador==0)
        {
            textValorZ.setText(etiqueta3);

        }  else {

            textValorZ.setText("" + z);

        }

        //columna 5
        textNumeroDato.setTextSize(tamanoLetraResolucionIncluida);
        textNumeroDato.setTextColor(colorColumna3);
        textNumeroDato.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView textValorW = new TextView(context);
        textValorW.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        textValorW.setLayoutParams(layoutTexto);

        if(contador==0)
        {
            textValorW.setText(etiqueta4);

        }  else {

            textValorW.setText("" + w);

        }

        //columna 6
        textNumeroDato.setTextSize(tamanoLetraResolucionIncluida);
        textNumeroDato.setTextColor(colorColumna3);
        textNumeroDato.setGravity(Gravity.CENTER_HORIZONTAL);

        TextView textValorK = new TextView(context);
        textValorK.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        textValorK.setLayoutParams(layoutTexto);

        if(contador==0)
        {
            textValorK.setText(etiqueta5);

        }  else {

            textValorK.setText("" + k);

        }

        textValorY.setTextSize(tamanoLetraResolucionIncluida);
        textValorY.setTextColor(colorColumna3);
        textValorY.setGravity(Gravity.CENTER_HORIZONTAL);


        fila.setGravity(Gravity.CENTER_HORIZONTAL);
        //adicionar las tres columnas a la fila
        fila.addView(textNumeroDato);
        fila.addView(textValorX);
        fila.addView(textValorY);
        fila.addView(textValorZ);
        fila.addView(textValorW);
        fila.addView(textValorK);



        //Adicionar TabRow a la Tabla
        table.addView( fila, new TableLayout.LayoutParams(LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));


    }


    private void removerFilas() {


        if (contador > 1) {

            table.removeAllViews();
            contador=-1;

        }

    }
}

