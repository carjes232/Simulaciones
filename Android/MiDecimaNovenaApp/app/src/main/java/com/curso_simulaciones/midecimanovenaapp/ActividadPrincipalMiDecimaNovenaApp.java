package com.curso_simulaciones.midecimanovenaapp;

import android.app.Activity;
import android.content.Intent;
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

import com.curso_simulaciones.midecimanovenaapp.actividades_secundarias.ActividadSecundaria_1;
import com.curso_simulaciones.midecimanovenaapp.actividades_secundarias.ActividadSecundaria_2;
import com.curso_simulaciones.midecimanovenaapp.actividades_secundarias.ActividadSecundaria_3;
import com.curso_simulaciones.midecimanovenaapp.datos.AlmacenDatosRAM;

public class ActividadPrincipalMiDecimaNovenaApp extends Activity{

    private int tamanoLetraResolucionIncluida;
    private int margenesResolucionIncluida;

    private Button botonUno, botonDos, botonTres, botonCuatro;

    private ImageView imagen1,imagen2;




    public void onCreate(Bundle savedInstanceState){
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
        margenesResolucionIncluida = (int)(1.2f* tamanoLetraResolucionIncluida);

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
        imagen1.setImageResource(R.drawable.welcome);

        imagen2=new ImageView(this);
        imagen2.setImageResource(R.drawable.adivina);

        botonUno = new Button(this);
        botonUno.setTextSize(TypedValue.COMPLEX_UNIT_SP,tamanoLetraResolucionIncluida);
        botonUno.setText("UNO");
        botonUno.getBackground().setColorFilter(Color.rgb(220, 156, 80), PorterDuff.Mode.MULTIPLY);

        botonDos = new Button(this);
        botonDos.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonDos.setText("DOS");
        botonDos.getBackground().setColorFilter(Color.rgb(220, 156, 80), PorterDuff.Mode.MULTIPLY);

        botonTres = new Button(this);
        botonTres.setTextSize(TypedValue.COMPLEX_UNIT_SP,tamanoLetraResolucionIncluida);
        botonTres.setText("TRES");
        botonTres.getBackground().setColorFilter(Color.rgb(220, 156, 80), PorterDuff.Mode.MULTIPLY);
        botonTres.setEnabled(false);

        botonCuatro = new Button(this);
        botonCuatro.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonCuatro.setText("CUATRO");
        botonCuatro.getBackground().setColorFilter(Color.rgb(220, 156, 80), PorterDuff.Mode.MULTIPLY);
        botonCuatro.setEnabled(false);

        }//fin método crearElementosGUI



    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {
        int a = margenesResolucionIncluida;

        LinearLayout linear_layout_principal = new LinearLayout(this);

        linear_layout_principal.setOrientation(LinearLayout.VERTICAL);
        linear_layout_principal.setGravity(Gravity.CENTER_HORIZONTAL);
        linear_layout_principal.setGravity(Gravity.FILL);
        linear_layout_principal.setBackgroundColor(Color.rgb(255, 252, 131));
        linear_layout_principal.setWeightSum(10f);

        //LinearLayout primera fila
        LinearLayout linear_layout_primera_fila = new LinearLayout(this);
        linear_layout_primera_fila.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_primera_fila.setGravity(Gravity.FILL);
        linear_layout_primera_fila.setBackgroundColor(Color.DKGRAY);
        LinearLayout.LayoutParams parametros_primera_fila = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);//ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_primera_fila.weight = 7.0f;
        parametros_primera_fila.setMargins(a,a,a,a);
        linear_layout_primera_fila.setLayoutParams(parametros_primera_fila);
        linear_layout_primera_fila.setWeightSum(1);

        //imagen primera fila
        LinearLayout.LayoutParams parametros_pegado_imagen1 = new LinearLayout.LayoutParams(0,android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_pegado_imagen1.weight = 1.0f;
        parametros_pegado_imagen1.setMargins(a,a,a,a);
        linear_layout_primera_fila.addView(imagen1, parametros_pegado_imagen1);


        //LinearLayout segunda fila
        LinearLayout linear_layout_segunda_fila = new LinearLayout(this);
        linear_layout_segunda_fila.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_segunda_fila.setGravity(Gravity.FILL);
        linear_layout_segunda_fila.setBackgroundColor(Color.LTGRAY);
        LinearLayout.LayoutParams parametros_segunda_fila = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,0);// ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_segunda_fila.weight = 3.0f;
        parametros_segunda_fila.setMargins(a,a,a,a);
        linear_layout_segunda_fila.setWeightSum(10.0f);
        linear_layout_segunda_fila.setLayoutParams(parametros_segunda_fila);

        //segunda fila primera columna

        LinearLayout linear_layout_segunda_fila_primera_columna = new LinearLayout(this);
        linear_layout_segunda_fila_primera_columna.setOrientation(LinearLayout.VERTICAL);
        linear_layout_segunda_fila_primera_columna.setGravity(Gravity.FILL);
        linear_layout_segunda_fila_primera_columna.setBackgroundColor(Color.LTGRAY);
        LinearLayout.LayoutParams parametros_segunda_fila_primera_columna = new LinearLayout.LayoutParams(0,ViewGroup.LayoutParams.MATCH_PARENT);// ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_segunda_fila_primera_columna.weight = 8.0f;
        parametros_segunda_fila_primera_columna.setMargins(a,a,a,a);
        linear_layout_segunda_fila_primera_columna.setWeightSum(1);
        linear_layout_segunda_fila_primera_columna.setLayoutParams(parametros_segunda_fila_primera_columna);

        //imagen primera fila
        LinearLayout.LayoutParams parametros_pegado_imagen2 = new LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT,0);
        parametros_pegado_imagen2.weight = 1.0f;
        parametros_pegado_imagen2.setMargins(a,a,a,a);
        linear_layout_segunda_fila_primera_columna.addView(imagen2, parametros_pegado_imagen2);


        //linearLayout segunda fila segunda columna

        LinearLayout linear_layout_segunda_fila_segunda_columna = new LinearLayout(this);
        linear_layout_segunda_fila_segunda_columna.setOrientation(LinearLayout.VERTICAL);
        linear_layout_segunda_fila_segunda_columna.setGravity(Gravity.FILL);
        linear_layout_segunda_fila_segunda_columna.setBackgroundColor(Color.LTGRAY);
        LinearLayout.LayoutParams parametros_segunda_fila_segunda_columna = new LinearLayout.LayoutParams(0,ViewGroup.LayoutParams.MATCH_PARENT);// ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_segunda_fila_segunda_columna.weight = 2.0f;
        linear_layout_segunda_fila_segunda_columna.setGravity(Gravity.CENTER);
        linear_layout_segunda_fila_segunda_columna.setWeightSum(4.0f);
        linear_layout_segunda_fila_segunda_columna.setLayoutParams(parametros_segunda_fila_segunda_columna);


        LinearLayout.LayoutParams parametros_pegado_botones = new LinearLayout.LayoutParams( android.view.ViewGroup.LayoutParams.MATCH_PARENT,0);
        parametros_pegado_botones.weight = 1.0f;
        linear_layout_segunda_fila_segunda_columna.addView(botonUno, parametros_pegado_botones);
        linear_layout_segunda_fila_segunda_columna.addView(botonDos, parametros_pegado_botones);
        linear_layout_segunda_fila_segunda_columna.addView(botonTres, parametros_pegado_botones);
        linear_layout_segunda_fila_segunda_columna.addView(botonCuatro, parametros_pegado_botones);


        linear_layout_segunda_fila.addView(linear_layout_segunda_fila_primera_columna, parametros_segunda_fila_primera_columna);
        linear_layout_segunda_fila.addView(linear_layout_segunda_fila_segunda_columna, parametros_segunda_fila_segunda_columna);



        linear_layout_principal.addView(linear_layout_primera_fila, parametros_primera_fila);
        linear_layout_principal.addView(linear_layout_segunda_fila, parametros_segunda_fila);



        return linear_layout_principal;

    }//fin método crearGUI



    /*Administra los eventos de la GUI*/
    private void eventos() {

        //evento del boton con etiqueta UNO
        botonUno.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                lanzarActividadSecundaria_1();
            }
        });


        //evento del boton con etiqueta UNO
        botonDos.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                lanzarActividadSecundaria_2();
            }
        });

        //evento del boton con etiqueta UNO
        botonTres.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                lanzarActividadSecundaria_3();
            }
        });


    }//fin método eventos

    //métodos que lanzar las actividades secundarias
    private void lanzarActividadSecundaria_1(){


        Intent intent = new Intent(this, ActividadSecundaria_1.class);
        startActivity(intent);

    }


    private void lanzarActividadSecundaria_2(){


        Intent intent = new Intent(this, ActividadSecundaria_2.class);
        startActivity(intent);

    }

    private void lanzarActividadSecundaria_3(){


        Intent intent = new Intent(this, ActividadSecundaria_3.class);
        startActivity(intent);
    }//fin método eventos



    /* Métodos automático*/

    protected void onResume(){
        super.onResume();

        if(AlmacenDatosRAM.habilitar_boton_tres==true){
            botonTres.setEnabled(true);
        } else {

            botonTres.setEnabled(false);

        }
    }


    protected void onDestroy() {

        //Volver los valores de los daos a su estado por defecto
        AlmacenDatosRAM.nombreImagen1 = "Xxxx";
        AlmacenDatosRAM.nombreImagen2 = "Xxxx";

        this.finish();
        super.onDestroy();
    }

    /* Métodos automáticos*/





}//fin Actividad
