package com.curso_simulaciones.miexamenmodulo_8_app;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;

import com.curso_simulaciones.miexamenmodulo_8_app.datos.AlmacenDatosRAM;
import com.curso_simulaciones.miexamenmodulo_8_app.vista.Pizarra;

public class ActividadPrincipalMiExamenModulo_8_App extends Activity {

    private Pizarra pizarra;

    private int tamanoLetraResolucionIncluida;
    private int margenesResolucionIncluida;

    private Button botonUno, botonDos, botonTres, botonCuatro, botonCinco;

    private ImageView imagen1;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        gestionarResolucion();

        //para crear elementos de la GUI
        crearElementosGUI();

        //para informar cómo se debe pegar el adminitrador de
        //diseño obtenido con el método GUI
        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);


        //pegar el contenedor con la GUI
        this.setContentView(crearGUI(), parametro_layout_principal);

        //para administrar los eventos
        eventos();


    } //fin del método onCreate

    private void gestionarResolucion() {

        //independencia de la resolución de la pantalla
        DisplayMetrics displayMetrics = this.getApplicationContext().getResources().getDisplayMetrics();
        int alto = displayMetrics.heightPixels;
        int ancho = displayMetrics.widthPixels;
        int dimensionReferencia;

        //tomar el menor valor entre alto y ancho de pantalla
        if (alto > ancho) {

            dimensionReferencia = ancho;
        } else {

            dimensionReferencia = alto;
        }


        //una estimación de un buen tamaño
        int tamanoLetra = dimensionReferencia / 22;


        //tamano de letra para usar acomodado a la resolución de pantalla
        tamanoLetraResolucionIncluida = (int) (tamanoLetra / displayMetrics.scaledDensity);
        margenesResolucionIncluida = (int) (1.2f * tamanoLetraResolucionIncluida);

        //guardar en el almacen de datos para que otras clases la accedan fácilmente
        AlmacenDatosRAM.tamanoLetraResolucionIncluida = tamanoLetraResolucionIncluida;


    }//fin método gestionarResolucion()

    /*método responsable de la creación de los elementos de la GUI*/
    /*método responsable de la creación de los elementos de la GUI*/
    private void crearElementosGUI() {


   /*
     1. El tamaño a usar de la letra tiene corrección de
        resolución y tamaño de pantalla.

     2. Se usa un diseño de color de botón especial
        PorterDuff.Mode.MULTIPLY. Podría usarse uno más sencillo
        Como por ejemplo boton.setBackgroundColor(Color.RED)
    */

        imagen1=new ImageView(this);
        imagen1.setImageResource(R.drawable.androidlogom);


        botonUno = new Button(this);
        botonUno.setTextSize(TypedValue.COMPLEX_UNIT_SP,tamanoLetraResolucionIncluida);
        botonUno.setText("UNO");
        botonUno.getBackground().setColorFilter(Color.RED, PorterDuff.Mode.MULTIPLY);
        botonUno.setEnabled(AlmacenDatosRAM.habilitar_boton_uno);

        botonDos = new Button(this);
        botonDos.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonDos.setText("DOS");
        botonDos.getBackground().setColorFilter(Color.RED, PorterDuff.Mode.MULTIPLY);
        botonDos.setEnabled(false);

        botonTres = new Button(this);
        botonTres.setTextSize(TypedValue.COMPLEX_UNIT_SP,tamanoLetraResolucionIncluida);
        botonTres.setText("TRES");
        botonTres.getBackground().setColorFilter(Color.RED, PorterDuff.Mode.MULTIPLY);
        botonTres.setEnabled(false);

        botonCuatro = new Button(this);
        botonCuatro.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonCuatro.setText("CUATRO");
        botonCuatro.getBackground().setColorFilter(Color.RED, PorterDuff.Mode.MULTIPLY);
        botonCuatro.setEnabled(false);

        botonCinco = new Button(this);
        botonCinco.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonCinco.setText("CINCO");
        botonCinco.getBackground().setColorFilter(Color.RED, PorterDuff.Mode.MULTIPLY);
        botonCinco.setEnabled(AlmacenDatosRAM.habilitar_boton_cinco);

        //crear pizarra sabiendo de antemano sus dimensiones
        pizarra = new Pizarra(this);
        pizarra.setBackgroundColor(Color.YELLOW);

    }//fin método crearElementosGUI

    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {
        int a = margenesResolucionIncluida/2;

        LinearLayout linear_layout_principal = new LinearLayout(this);

        linear_layout_principal.setOrientation(LinearLayout.VERTICAL);
        linear_layout_principal.setGravity(Gravity.CENTER_HORIZONTAL);
        linear_layout_principal.setGravity(Gravity.FILL);
        linear_layout_principal.setBackgroundColor(Color.rgb(221, 245, 246));
        linear_layout_principal.setWeightSum(10f);

        //LinearLayout primera fila
        LinearLayout linear_layout_primera_fila = new LinearLayout(this);
        linear_layout_primera_fila.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_primera_fila.setGravity(Gravity.CENTER);
        linear_layout_primera_fila.setGravity(Gravity.FILL);
        linear_layout_primera_fila.setBackgroundColor(Color.GREEN);
        LinearLayout.LayoutParams parametros_primera_fila = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);//ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_primera_fila.weight = 3.0f;
        parametros_primera_fila.setMargins(a,a,a,a);
        linear_layout_primera_fila.setLayoutParams(parametros_primera_fila);
        linear_layout_primera_fila.setWeightSum(5);

        //botones
        LinearLayout.LayoutParams parametros_pegado_botones = new LinearLayout.LayoutParams(0, android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_pegado_botones.weight = 1.0f;
        linear_layout_primera_fila.addView(botonUno, parametros_pegado_botones);
        linear_layout_primera_fila.addView(botonDos, parametros_pegado_botones);
        linear_layout_primera_fila.addView(botonTres, parametros_pegado_botones);
        linear_layout_primera_fila.addView(botonCuatro, parametros_pegado_botones);
        linear_layout_primera_fila.addView(botonCinco, parametros_pegado_botones);


        //LinearLayout segunda fila
        LinearLayout linear_layout_segunda_fila = new LinearLayout(this);
        linear_layout_segunda_fila.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_segunda_fila.setGravity(Gravity.CENTER);
        linear_layout_segunda_fila.setGravity(Gravity.FILL);
        linear_layout_segunda_fila.setBackgroundColor(Color.CYAN);
        LinearLayout.LayoutParams parametros_segunda_fila = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,0);// ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_segunda_fila.weight = 7.0f;
        parametros_segunda_fila.setMargins(a,a,a,a);
        linear_layout_segunda_fila.setWeightSum(10.0f);
        linear_layout_segunda_fila.setLayoutParams(parametros_segunda_fila);

        //segunda fila primera columna

        LinearLayout linear_layout_segunda_fila_primera_columna = new LinearLayout(this);
        linear_layout_segunda_fila_primera_columna.setOrientation(LinearLayout.VERTICAL);
        linear_layout_segunda_fila_primera_columna.setGravity(Gravity.FILL);
        linear_layout_segunda_fila_primera_columna.setGravity(Gravity.CENTER);
        linear_layout_segunda_fila_primera_columna.setBackgroundColor(Color.WHITE);
        LinearLayout.LayoutParams parametros_segunda_fila_primera_columna = new LinearLayout.LayoutParams(0,ViewGroup.LayoutParams.MATCH_PARENT);// ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_segunda_fila_primera_columna.weight = 7.0f;
        parametros_segunda_fila_primera_columna.setMargins(a,a*0,a,a*0);
        linear_layout_segunda_fila_primera_columna.setWeightSum(1);
        linear_layout_segunda_fila_primera_columna.setLayoutParams(parametros_segunda_fila_primera_columna);

        //pizarra para primera columna segunda fila

        linear_layout_segunda_fila_primera_columna.addView(pizarra);

        //linearLayout segunda fila segunda columna

        LinearLayout linear_layout_segunda_fila_segunda_columna = new LinearLayout(this);
        linear_layout_segunda_fila_segunda_columna.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_segunda_fila_segunda_columna.setGravity(Gravity.FILL);
        linear_layout_segunda_fila_segunda_columna.setBackgroundColor(Color.CYAN);
        LinearLayout.LayoutParams parametros_segunda_fila_segunda_columna = new LinearLayout.LayoutParams(0,ViewGroup.LayoutParams.MATCH_PARENT);// ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_segunda_fila_segunda_columna.weight = 3.0f;
        parametros_segunda_fila_segunda_columna.setMargins(a,a*0,a,a*0);
        linear_layout_segunda_fila_segunda_columna.setGravity(Gravity.CENTER);
        linear_layout_segunda_fila_segunda_columna.setWeightSum(1.0f);
        linear_layout_segunda_fila_segunda_columna.setLayoutParams(parametros_segunda_fila_segunda_columna);

        //imagen para segunda fila segunda columna

        LinearLayout.LayoutParams parametros_pegado_imagen1 = new LinearLayout.LayoutParams(0,android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_pegado_imagen1.weight = 1.0f;
        parametros_pegado_imagen1.setMargins(a,a,a,a);

        linear_layout_segunda_fila_segunda_columna.addView(imagen1, parametros_pegado_imagen1);

        linear_layout_segunda_fila.addView(linear_layout_segunda_fila_primera_columna,parametros_segunda_fila_primera_columna);
        linear_layout_segunda_fila.addView(linear_layout_segunda_fila_segunda_columna,parametros_segunda_fila_segunda_columna);



        linear_layout_principal.addView(linear_layout_primera_fila, parametros_primera_fila);
        linear_layout_principal.addView(linear_layout_segunda_fila, parametros_segunda_fila);


        return linear_layout_principal;

    }//fin método crearGUI

    /*Administra los eventos de la GUI*/
    private void eventos() {

        //evento del boton con etiqueta UNO
        botonUno.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                pizarra.setBackgroundColor(Color.WHITE);
                AlmacenDatosRAM.habilitar_boton_cinco = true;
                AlmacenDatosRAM.habilitar_boton_uno = false;
                botonUno.setEnabled(AlmacenDatosRAM.habilitar_boton_uno);
                botonCinco.setEnabled(AlmacenDatosRAM.habilitar_boton_cinco);
            }
        });


        //evento del boton con etiqueta DOS sin evento
        botonDos.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {


            }
        });

        //evento del boton con etiqueta TRES sin evento
        botonTres.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {


            }
        });


        //evento del boton con etiqueta CUATRO sin evento

        botonCuatro.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {


            }
        });

        //evento del boton con etiqueta CINCO

        botonCinco.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {
                botonUno.getBackground().setColorFilter(Color.BLUE, PorterDuff.Mode.MULTIPLY);
                botonDos.getBackground().setColorFilter(Color.BLUE, PorterDuff.Mode.MULTIPLY);
                botonTres.getBackground().setColorFilter(Color.BLUE, PorterDuff.Mode.MULTIPLY);
                botonCuatro.getBackground().setColorFilter(Color.BLUE, PorterDuff.Mode.MULTIPLY);
                botonCinco.getBackground().setColorFilter(Color.BLUE, PorterDuff.Mode.MULTIPLY);
            }
        });


    }//fin método eventos

    protected void onDestroy() {

        //Volver los valores de los daos a su estado por defecto
        AlmacenDatosRAM.habilitar_boton_uno = true;
        AlmacenDatosRAM.habilitar_boton_cinco = false;

        this.finish();
        super.onDestroy();
    }

    /* Métodos automáticos*/


}//fin Actividad
