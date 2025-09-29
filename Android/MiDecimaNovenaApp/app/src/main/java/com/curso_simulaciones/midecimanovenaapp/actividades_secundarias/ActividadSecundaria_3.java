package com.curso_simulaciones.midecimanovenaapp.actividades_secundarias;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.Gravity;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.curso_simulaciones.midecimanovenaapp.R;
import com.curso_simulaciones.midecimanovenaapp.datos.AlmacenDatosRAM;

public class ActividadSecundaria_3 extends Activity {

    private int tamanoLetraResolucionIncluida;
    private int margenesResolucionIncluida;

    private TextView textImagen;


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

    private void gestionarResolucion(){


        tamanoLetraResolucionIncluida = (int)(0.8f* AlmacenDatosRAM.tamanoLetraResolucionIncluida);
        margenesResolucionIncluida = (int)(1.2f* AlmacenDatosRAM.tamanoLetraResolucionIncluida);


    }//fin método gestionarResolucion()

    /*método responsable de la creación de los elementos de la GUI*/
    private void crearElementosGUI(){
        textImagen = new TextView((this));
        textImagen.setGravity(Gravity.FILL_VERTICAL);
        textImagen.setBackgroundColor(Color.GREEN);
        textImagen.setTextSize(tamanoLetraResolucionIncluida);
        textImagen.setPadding(margenesResolucionIncluida, 0, 0, 0);
        textImagen.setText("La imagen de la AplicacionSecundaria_1 se denomina " + AlmacenDatosRAM.nombreImagen1+
                " y la de la AplicacionSecundaria_2 se denomina "+ AlmacenDatosRAM.nombreImagen2);
        textImagen.setGravity(Gravity.CENTER);
        textImagen.setTextColor(Color.BLACK);


    }//fin método crearElementosGUI

    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI(){
        int a = margenesResolucionIncluida;
        LinearLayout linearPrincipal = new LinearLayout(this);

        linearPrincipal.setOrientation(LinearLayout.VERTICAL);
        linearPrincipal.setGravity(Gravity.CENTER_HORIZONTAL);
        linearPrincipal.setGravity(Gravity.FILL);
        linearPrincipal.setBackgroundColor(Color.rgb(255, 252, 131));
        linearPrincipal.setWeightSum(10f);

        LinearLayout.LayoutParams parametros_pegado_text_view = new LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT,0);
        parametros_pegado_text_view.weight = 5.0f;
        parametros_pegado_text_view.setMargins(a,a,a,a);

        linearPrincipal.addView(textImagen, parametros_pegado_text_view);


        return linearPrincipal;


    }//fin método crearGUI

    /*Administra los eventos de la GUI*/
    private void eventos(){


    }//fin método eventos
}
