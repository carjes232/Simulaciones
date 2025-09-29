package com.curso_simulaciones.micuadragesimasegundaapp.actividades_secundarias;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Build;
import android.os.Bundle;
import android.support.annotation.RequiresApi;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;


import com.curso_simulaciones.micuadragesimasegundaapp.R;
import com.curso_simulaciones.micuadragesimasegundaapp.comunicaciones.ClientePubSubMQTT;
import com.curso_simulaciones.micuadragesimasegundaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.micuadragesimasegundaapp.utilidades.Gaussimetro;
import com.curso_simulaciones.micuadragesimasegundaapp.utilidades.Boton;
import com.curso_simulaciones.micuadragesimasegundaapp.utilidades.Luxometro;

import org.json.JSONException;
import org.json.JSONObject;

public class ActividadComoClientePubMQTT extends Activity implements Runnable  {


    private int tamanoLetraResolucionIncluida;
    private int COLOR_1 = Color.parseColor("#4A866E");
    private Boton bx, by, bz, b;
    private Gaussimetro gaussimetro;
    private Luxometro luxometro;

    protected TextView textviewRol;
    private TextView textviewAviso;

    protected Button botonConectar;
    private float medida_gaussimetro, medida_luxometro;
    private int componente_campo = 4;

    private ClientePubSubMQTT cliente;

    private Thread hilo;

    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        gestionarResolucion();

        //para crear elementos de la GUI
        crearElementosGUI();

        /*
        Para informar cómo se debe pegar el administrador de
        diseño LinearLayout obtenido con el método crearGui()
        */
        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);


        //pegar el contenedor con la GUI
        this.setContentView(crearGUI(), parametro_layout_principal);

        eventos();

        crearCliente();

        hilo = new Thread(this);



    }//fin del método onCreate

    private void gestionarResolucion() {

        //tamano de letra para usar acomodado a la resolución de pantalla
        tamanoLetraResolucionIncluida = (int) (0.8 * AlmacenDatosRAM.tamanoLetraResolucionIncluida);

    }


    private void crearElementosGUI() {

        //botones
        bx = new Boton(this);
        bx.setImagen(R.drawable.bx);
        by = new Boton(this);
        by.setImagen(R.drawable.by);
        bz = new Boton(this);
        bz.setImagen(R.drawable.bz);
        b = new Boton(this);
        b.setImagen(R.drawable.b);

        gaussimetro = new Gaussimetro(this);
        gaussimetro.captarSensor(this);
        gaussimetro.setUnidades(" m.s-2");
        gaussimetro.setRango(0, 50);//????
        gaussimetro.setAngulosSectores(50, 100, 100);
        gaussimetro.setColorFranjaDinámica(Color.rgb(0,255,0));
        gaussimetro.captarSensor(this);

        luxometro = new Luxometro(this);
        luxometro.captarSensor(this);
        luxometro.setUnidades("lx");
        luxometro.captarSensor(this);

        textviewRol = new TextView(this);
        textviewRol.setTextSize(TypedValue.COMPLEX_UNIT_SP, (int)(2f*tamanoLetraResolucionIncluida));
        textviewRol.setBackgroundColor(Color.parseColor("#ADB395"));
        textviewRol.setText("PUB");
        textviewRol.setTextColor(Color.parseColor("#14715C"));
        textviewRol.setGravity(Gravity.CENTER);
        textviewRol.setEnabled(false);

        textviewAviso = new TextView(this);
        textviewAviso.setTextSize(TypedValue.COMPLEX_UNIT_SP, (int)(0.8*tamanoLetraResolucionIncluida));
        textviewAviso.setBackgroundColor(Color.parseColor("#ADB395"));
        textviewAviso.setTextColor(Color.parseColor("#14715C"));
        textviewAviso.setGravity(Gravity.CENTER);


        botonConectar = new Button(this);
        botonConectar.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        botonConectar.setText("CONECTAR");
        botonConectar.getBackground().setColorFilter(COLOR_1, PorterDuff.Mode.MULTIPLY);
        botonConectar.setTextSize(tamanoLetraResolucionIncluida);

    }


    private LinearLayout crearGUI() {

        //LinearLayoutPrincipal
        LinearLayout linearLayoutPrincipal = new LinearLayout(this);
        linearLayoutPrincipal.setOrientation(LinearLayout.VERTICAL);
        linearLayoutPrincipal.setBackgroundColor(Color.BLACK);
        linearLayoutPrincipal.setWeightSum(10f);

        //LinearLayout primera fila
        LinearLayout linearLayoutFilaUno = new LinearLayout(this);
        linearLayoutFilaUno.setBackgroundColor(Color.parseColor("#507898"));

        //LinearLayout segunda fila
        LinearLayout linearLayoutFilaDos = new LinearLayout(this);
        linearLayoutFilaDos.setBackgroundColor(Color.parseColor("#507898"));
        linearLayoutFilaDos.setWeightSum(10f);

        //linear segunda columna izquierda
        LinearLayout linearLayoutColumnaDosIzquierda = new LinearLayout(this);

        //linear segunda columna derecha
        LinearLayout linearLayoutColumnaDosDerecha = new LinearLayout(this);
        linearLayoutColumnaDosDerecha.setOrientation(LinearLayout.VERTICAL);
        linearLayoutColumnaDosDerecha.setWeightSum(4f);

        //LinearLayout tercera fila
        LinearLayout linearLayoutFilaTres = new LinearLayout(this);
        linearLayoutFilaTres.setBackgroundColor(Color.parseColor("#507898"));


        //LinearLayout fila 4
        LinearLayout linearLayoutFilaCuatro = new LinearLayout(this);
        linearLayoutFilaCuatro.setOrientation(LinearLayout.HORIZONTAL);
        linearLayoutFilaCuatro.setBackgroundColor(Color.parseColor("#507898"));


        //LinearLayout fila 5
        LinearLayout linearLayoutFilaCinco = new LinearLayout(this);
        linearLayoutFilaCinco.setOrientation(LinearLayout.HORIZONTAL);
        linearLayoutFilaCinco.setBackgroundColor(Color.parseColor("#507898"));

        //pegar las filas en el principal
        LinearLayout.LayoutParams parametrosFilaUno = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametrosFilaUno.weight = 1.0f;
        linearLayoutFilaUno.setLayoutParams(parametrosFilaUno);

        LinearLayout.LayoutParams parametrosFilaDos = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametrosFilaDos.weight = 3.75f;
        linearLayoutFilaDos.setLayoutParams(parametrosFilaDos);

        LinearLayout.LayoutParams parametrosFilaTres = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametrosFilaTres.weight = 3.75f;
        linearLayoutFilaTres.setLayoutParams(parametrosFilaTres);

        LinearLayout.LayoutParams parametrosFilaCuatro = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametrosFilaCuatro.weight = 0.5f;
        linearLayoutFilaCuatro.setLayoutParams(parametrosFilaCuatro);

        LinearLayout.LayoutParams parametrosFilaCinco = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametrosFilaCinco.weight = 1.0f;
        linearLayoutFilaCinco.setLayoutParams(parametrosFilaCinco);

        linearLayoutPrincipal.addView(linearLayoutFilaUno);
        linearLayoutPrincipal.addView(linearLayoutFilaDos);
        linearLayoutPrincipal.addView(linearLayoutFilaTres);
        linearLayoutPrincipal.addView(linearLayoutFilaCuatro);
        linearLayoutPrincipal.addView(linearLayoutFilaCinco);

        //pegar columnas izquierda y derecha a la fila dos
        LinearLayout.LayoutParams parametrosColumnaDosIzquierda = new LinearLayout.LayoutParams(0,ViewGroup.LayoutParams.MATCH_PARENT);
        parametrosColumnaDosIzquierda.weight = 8.0f;
        linearLayoutFilaDos.addView(linearLayoutColumnaDosIzquierda,parametrosColumnaDosIzquierda);

        LinearLayout.LayoutParams parametrosColumnaDosDerecha = new LinearLayout.LayoutParams(0,ViewGroup.LayoutParams.MATCH_PARENT);
        parametrosColumnaDosDerecha.weight = 2.0f;
        linearLayoutFilaDos.addView(linearLayoutColumnaDosDerecha,parametrosColumnaDosDerecha);

        //Adicionar gaussimetro a la columna dos izquierda
        linearLayoutColumnaDosIzquierda.addView(gaussimetro);

        //pegar botones
        LinearLayout.LayoutParams parametrosPegadoBotonesAceleracion = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT,0);
        parametrosPegadoBotonesAceleracion.weight = 1.0f;
        linearLayoutColumnaDosDerecha.addView(bx,parametrosPegadoBotonesAceleracion);
        linearLayoutColumnaDosDerecha.addView(by,parametrosPegadoBotonesAceleracion);
        linearLayoutColumnaDosDerecha.addView(bz,parametrosPegadoBotonesAceleracion);
        linearLayoutColumnaDosDerecha.addView(b,parametrosPegadoBotonesAceleracion);


        //Adicionar a la fila 1 EditText rol
        LinearLayout.LayoutParams parametrosPegadoEditTextRol = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        linearLayoutFilaUno.setGravity(Gravity.CENTER);
        //textviewRol.setPadding(20, 20, 20, 20);
        //parametrosPegadoEditTextRol.setMargins(20, 20, 20, 20);
        textviewRol.setLayoutParams(parametrosPegadoEditTextRol);
        linearLayoutFilaUno.addView(textviewRol);


        //Adicionar a la fila tres el acelerómetro
        LinearLayout.LayoutParams parametrosPegadoLuxometro = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        linearLayoutFilaTres.setGravity(Gravity.CENTER);
        linearLayoutFilaTres.addView(luxometro,parametrosPegadoLuxometro);

        //Adicionar a la fila 4 el aviso
        LinearLayout.LayoutParams parametrosPegadoAviso = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);
        linearLayoutFilaCuatro.addView(textviewAviso, parametrosPegadoAviso);

        //pegado botones a la fila 4
        LinearLayout.LayoutParams parametrosPegadoBotones = new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.MATCH_PARENT);
        parametrosPegadoBotones.weight = 1.0f;

        //Adicionar a la fila 5 botón
        linearLayoutFilaCinco.addView(botonConectar, parametrosPegadoBotones);


        return linearLayoutPrincipal;
    }


    protected void eventos(){

        bx.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {


                gaussimetro.setComponenteGaussimetro(1);

                componente_campo = 1;


            }
        });

        by.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                gaussimetro.setComponenteGaussimetro(2);

                componente_campo = 2;


            }
        });

        bz.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                gaussimetro.setComponenteGaussimetro(3);

                componente_campo = 3;



            }
        });

        b.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                gaussimetro.setComponenteGaussimetro(4);

                componente_campo = 4;


            }
        });

        //evento cliente
        botonConectar.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {

                if (botonConectar.getText() == "CONECTAR") {
                    botonConectar.setText("EMPEZAR");
                    //conectar cliente
                    cliente.conectar();


                } else {


                    hilo.start();
                    botonConectar.setEnabled(false);

                }

            }
        });

    }


    public void crearCliente() {

        cliente = new ClientePubSubMQTT(this);


    }


    protected void onResume() {
        super.onResume();

    }


    protected void onPause() {
        super.onPause();
        hilo=null;
        if(cliente!=null)
            cliente.desconectar();//no estaba, se está reventando

    }


    @RequiresApi(api = Build.VERSION_CODES.KITKAT)
    public void run() {

        while (true) {

            try {
                Thread.sleep(200);//estaba 1000);

            } catch (InterruptedException e) {
                e.printStackTrace();
            }


            //escribir IoT
            escribir();
            //actualizar aqui estado de conexión
            actualizarAviso();

        }


    }


    /*
    comunicaciones IoT PUB
     */


    //lo cambie por este
    private void escribir(){

        //escribir (enviar) datos al cliente
        String dato = getStringJSON();
        byte[] dato_en_byte = dato.getBytes();
        if (dato_en_byte != null) {
            cliente.setEnviarMensajes(dato_en_byte);

        }
    }


    private String getStringJSON(){

        JSONObject obj = new JSONObject();

        try {

            medida_gaussimetro = gaussimetro.getMedida();
            medida_luxometro = luxometro.getMedida();
            obj.put("componente", componente_campo);
            obj.put("valor_gaussimetro", medida_gaussimetro);
            obj.put("valor_luxometro", medida_luxometro);

        } catch (JSONException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

        //convertir a String
        return obj.toString();

    }


    private void actualizarAviso(){

        textviewAviso.setText("Estado conexión IoT:" + AlmacenDatosRAM.conectado_PubSub);

    }



}


