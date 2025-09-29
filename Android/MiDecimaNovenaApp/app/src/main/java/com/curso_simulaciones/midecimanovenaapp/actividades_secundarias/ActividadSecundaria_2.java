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

public class ActividadSecundaria_2 extends Activity {
    private int tamanoLetraResolucionIncluida;
    private int margenesResolucionIncluida;

    private TextView textImagen2;
    private EditText editImagen2;

    private ImageView imagen;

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
        textImagen2 = new TextView((this));
        textImagen2.setGravity(Gravity.FILL_VERTICAL);
        textImagen2.setBackgroundColor(Color.GREEN);
        textImagen2.setTextSize(tamanoLetraResolucionIncluida);
        textImagen2.setPadding(margenesResolucionIncluida, 0, 0, 0);
        textImagen2.setText("NOMBRE");
        textImagen2.setGravity(Gravity.CENTER);
        textImagen2.setTextColor(Color.BLACK);

        editImagen2 = new EditText(this);
        editImagen2.setTextSize(tamanoLetraResolucionIncluida);
        editImagen2.setText(AlmacenDatosRAM.nombreImagen2);

        imagen = new ImageView(this);
        imagen.setImageResource(R.drawable.perro);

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

        //LinearLayout primera fila de abajo a arriba
        LinearLayout linear_layout_primera_fila = new LinearLayout(this);
        linear_layout_primera_fila.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_primera_fila.setGravity(Gravity.FILL);
        linear_layout_primera_fila.setBackgroundColor(Color.DKGRAY);
        LinearLayout.LayoutParams parametros_primera_fila = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);//ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_primera_fila.weight = 9.0f;
        parametros_primera_fila.setMargins(a,a,a,a);
        linear_layout_primera_fila.setLayoutParams(parametros_primera_fila);
        linear_layout_primera_fila.setWeightSum(1);

        //imagen primera fila de abajo a arriba
        LinearLayout.LayoutParams parametros_pegado_imagen1 = new LinearLayout.LayoutParams(0,android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_pegado_imagen1.weight = 1.0f;
        parametros_pegado_imagen1.setMargins(a,a,a,a);
        linear_layout_primera_fila.addView(imagen, parametros_pegado_imagen1);

        //LinearLayout segunda fila de abajo a arriba
        LinearLayout linear_layout_segunda_fila = new LinearLayout(this);
        linear_layout_segunda_fila.setOrientation(LinearLayout.HORIZONTAL);
        linear_layout_segunda_fila.setGravity(Gravity.FILL);
        linear_layout_segunda_fila.setBackgroundColor(Color.DKGRAY);
        LinearLayout.LayoutParams parametros_segunda_fila = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);//ViewGroup.LayoutParams.WRAP_CONTENT);
        parametros_segunda_fila.weight = 1.0f;
        parametros_segunda_fila.setMargins(a,a,a,a);
        linear_layout_segunda_fila.setLayoutParams(parametros_segunda_fila);
        linear_layout_segunda_fila.setWeightSum(3.0f);
        linear_layout_segunda_fila.setGravity(Gravity.CENTER);

        //objetos segunda fila de abajo a arriba
        LinearLayout.LayoutParams parametros_pegado_text_view = new LinearLayout.LayoutParams(0,android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_pegado_text_view.weight = 2.0f;
        parametros_pegado_text_view.setMargins(a,a,a,a);

        LinearLayout.LayoutParams parametros_pegado_edit_text = new LinearLayout.LayoutParams(0,android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        parametros_pegado_edit_text.weight = 1.0f;
        parametros_pegado_edit_text.setMargins(a,a,a,a);

        linear_layout_segunda_fila.addView(textImagen2, parametros_pegado_text_view);
        linear_layout_segunda_fila.addView(editImagen2, parametros_pegado_edit_text);

        linearPrincipal.addView(linear_layout_segunda_fila, parametros_segunda_fila);
        linearPrincipal.addView(linear_layout_primera_fila, parametros_primera_fila);



        return linearPrincipal;


    }//fin método crearGUI


    /*Administra los eventos de la GUI*/
    private void eventos(){

    }//fin método eventos

    protected void onPause() {

        String nombreImagen2 = editImagen2.getText().toString();

        AlmacenDatosRAM.nombreImagen2 = nombreImagen2;

        AlmacenDatosRAM.habilitar_boton_tres = true;

        super.onPause();
    }

}//fin Actividad