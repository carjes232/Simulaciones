package com.curso_simulaciones.mivigesimaquintaapp.controlador;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.SeekBar;
import android.widget.TextView;

import com.curso_simulaciones.mivigesimaquintaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.mivigesimaquintaapp.vista.CR;
import com.curso_simulaciones.mivigesimaquintaapp.vista.Pizarra;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Cuerda;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.CuerpoRectangular;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Flecha;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Marca;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Masa;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.ObjetoLaboratorio;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Polea;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Regla;

public class ActividadControladora extends Activity {

    //variable tamaño de las letras basado en resolución de pantalla
    private int tamanoLetraResolucionIncluida;

    private Pizarra pizarra;
    //Objetos GUI necesarios
    private TextView text_m1, text_m2;
    private SeekBar seek_bar_m1, seek_bar_m2;
    private Button boton_empezar, boton_pausar;



    //valores de las variables
    private float m1 = 15;
    private float m2 = 10;

    //valores iniciales puntos escena
    //centros de masa de las masas
    private float x1_pixeles, x2_pixeles, y1_pixeles, y2_pixeles;
    //centros de masa de las poleas
    private float xp1, xp2, yp1, yp2, xp3, yp3;
    //radio de las poleas
    private float radio;

    //dimensiones de los bloques
    private float ancho_bloque_m1, alto_bloque_m1, ancho_bloque_m2, alto_bloque_m2;


    private Masa masa_1, masa_2;
    private Polea polea_1, polea_2, polea_3;
    private Flecha flecha_x, flecha_y;
    private CuerpoRectangular soporte1, soporte2, soporte3;
    private Cuerda cuerda_1, cuerda_2, cuerda_3, cuerda_4, cuerda_5;
    private Marca marca;

    private ObjetoLaboratorio[] objetos = new ObjetoLaboratorio[20];

    //hilo responsable de controlar la animación
    private HiloAnimacion hilo;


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

        //hilo que administrador los cálculos
        hilo = new HiloAnimacion(this);
        hilo.start();


        //para administrar los eventos
        eventos();


    }//fin onCreate

    /*Método auxiliar para asuntos de resolución*/
    private void gestionarResolucion() {

        tamanoLetraResolucionIncluida = (int) (0.8f * AlmacenDatosRAM.tamanoLetraResolucionIncluida);
        /*
        Según el diseño de la GUI se puede anticipar cuál es la
        dimensión de la pizarra. En este caso es el 80% del ancho
        de la pantalla y el 100% del alto de la misma
        El cálculo del alto y el ancho de la pantalla
        se hizo en la clase principal con el móvil
        en portrait y aquí estamos en posición lanscape.
        Por tanto troquemos alto por ancho y viceversa
        */
        CR.anchoPizarra = 0.80f*AlmacenDatosRAM.alto_pantalla;
        CR.altoPizarra = AlmacenDatosRAM.ancho_pantalla;


    }

    /*método responsable de la creación de los elementos de la GUI*/
    private void crearElementosGUI() {

        text_m1 = new TextView(this);
        text_m1.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        text_m1.setGravity(Gravity.CENTER);
        String marca_m1 = "MASA M1 \n 5 a 25 kg";//con salto de línea
        text_m1.setTextColor(Color.BLACK);
        text_m1.setText(marca_m1);

        text_m2 = new TextView(this);
        text_m2.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        text_m2.setGravity(Gravity.CENTER);
        text_m2.setTextColor(Color.BLACK);
        String marca_m2 = "MASA M2 \n 5 a 25 kg ";//con salto de línea
        text_m2.setText(marca_m2);


        seek_bar_m1 = new SeekBar(this);
        seek_bar_m1.setMax(20);
        seek_bar_m1.setProgress(15);//masa m1 inicial 15
        AlmacenDatosRAM.m1 = 15;
        seek_bar_m1.setScaleY(0.5f);


        seek_bar_m2 = new SeekBar(this);
        seek_bar_m2.setMax(20);
        seek_bar_m2.setProgress(10);//masa m2 inicial 510
        AlmacenDatosRAM.m2 = 10;
        seek_bar_m2.setScaleY(0.5f);


        boton_empezar = new Button(this);
        boton_empezar.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        boton_empezar.setText("EMPEZAR");


        boton_empezar.getBackground().setColorFilter(Color.rgb(220, 156, 80), PorterDuff.Mode.MULTIPLY);

        boton_pausar = new Button(this);
        boton_pausar.setTextSize(TypedValue.COMPLEX_UNIT_SP, tamanoLetraResolucionIncluida);
        boton_pausar.setText("PAUSAR");

        boton_pausar.getBackground().setColorFilter(Color.rgb(220, 156, 80), PorterDuff.Mode.MULTIPLY);
        boton_pausar.setEnabled(false);


        //crear pizarra sabiendo de antemano sus dimensiones
        pizarra = new Pizarra(this);
        pizarra.setBackgroundColor(Color.WHITE);
        pizarra.setSistemaCoordenadas(CR.pcApxX(60f),CR.pcApxY(10f),1, 1);

        crearObjetosLaboratorio();

    }//fin crearElementosGUI


    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {

        //el linear principal
        LinearLayout linear_principal = new LinearLayout(this);
        linear_principal.setOrientation(LinearLayout.HORIZONTAL);
        linear_principal.setWeightSum(10.0f);

        //linear secudario izquierda
        LinearLayout linear_izquierda = new LinearLayout(this);
        linear_izquierda.setWeightSum(1.0f);

        //linear secudario derecha
        LinearLayout linear_derecha = new LinearLayout(this);
        linear_derecha.setBackgroundColor(Color.YELLOW);
        linear_derecha.setWeightSum(6.0f);


        //pegar estos secundarios al princial
        LinearLayout.LayoutParams parametros_pegado_izquierdo = new LinearLayout.LayoutParams(0, android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        //ocupará el 80% de linear_principal
        parametros_pegado_izquierdo.weight = 8.0f;
        linear_principal.addView(linear_izquierda, parametros_pegado_izquierdo);

        //pegar estos secundarios al princial
        LinearLayout.LayoutParams parametros_pegado_derecho = new LinearLayout.LayoutParams(0, android.view.ViewGroup.LayoutParams.MATCH_PARENT);
        //ocupará el 20% de linear_principal
        parametros_pegado_derecho.weight = 2.0f;
        linear_principal.addView(linear_derecha, parametros_pegado_derecho);


        //pegar comonentes a linear_derecha.
        //ojo: el cero va a la derecha ya que se agregaran verticalmente
        linear_derecha.setOrientation(LinearLayout.VERTICAL);
        LinearLayout.LayoutParams parametros_pegado_componentes = new LinearLayout.LayoutParams(android.view.ViewGroup.LayoutParams.MATCH_PARENT, 0);
        //ocupará el 80% de linear_principal
        parametros_pegado_componentes.setMargins(5, 5, 5, 5);
        parametros_pegado_componentes.weight = 1.0f;

        linear_derecha.addView(text_m1, parametros_pegado_componentes);
        linear_derecha.addView(seek_bar_m1, parametros_pegado_componentes);

        linear_derecha.addView(text_m2, parametros_pegado_componentes);
        linear_derecha.addView(seek_bar_m2, parametros_pegado_componentes);
        linear_derecha.addView(boton_empezar, parametros_pegado_componentes);
        linear_derecha.addView(boton_pausar, parametros_pegado_componentes);

        //pegar la pizarra al linear izquierdo
        linear_izquierda.setOrientation(LinearLayout.VERTICAL);
        linear_izquierda.addView(pizarra);


        return linear_principal;
    }//fin gui

    private void eventos() {

        //evento botones
        boton_empezar.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {


                if (boton_empezar.getText() == "EMPEZAR") {

                    // hilo.pausa = false;
                    hilo.pausa = false;
                    seek_bar_m2.setEnabled(false);
                    seek_bar_m1.setEnabled(false);
                    boton_empezar.setText("NUEVO");
                    boton_pausar.setText("PAUSAR");
                    boton_pausar.setEnabled(true);

                } else {


                    //hilo.pausa=true;
                    hilo.pausa = true;
                    seek_bar_m2.setEnabled(true);
                    seek_bar_m1.setEnabled(true);
                    boton_empezar.setText("EMPEZAR");
                    boton_pausar.setEnabled(false);
                    hilo.tiempo = 0;

                }

            }


        });


        //evento del boton activar
        boton_pausar.setOnClickListener(new View.OnClickListener() {

            public void onClick(View v) {


                if (boton_pausar.getText() == "PAUSAR") {

                    boton_pausar.setText("CONTINUAR");
                    hilo.pausa = true;

                } else {


                    boton_pausar.setText("PAUSAR");
                    hilo.pausa = false;

                }

            }

        });



        //eventos seekbar

        // seek_bar_m1
        seek_bar_m1.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            int progressChanged = 0;

            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {

                int progressChanged = progress;
                m1 =5 + progressChanged;//5 será el valor mínimo

                actualizarValoresIniciales();


            }

            public void onStartTrackingTouch(SeekBar seekBar) {
                // TODO Auto-generated method stub
            }

            public void onStopTrackingTouch(SeekBar seekBar) {

            }

        });

        // seek_bar_m2
        seek_bar_m2.setOnSeekBarChangeListener(new SeekBar.OnSeekBarChangeListener() {
            int progressChanged = 0;

            public void onProgressChanged(SeekBar seekBar, int progress, boolean fromUser) {
                int progressChanged = progress;

                m2 = 5+progressChanged;//5 será el valor mínimo

                actualizarValoresIniciales();

            }

            public void onStartTrackingTouch(SeekBar seekBar) {
                // TODO Auto-generated method stub

            }

            public void onStopTrackingTouch(SeekBar seekBar) {

            }

        });

    }


    /*
    Crea los objetos cuerpo rígido con su estado inicia
    -X esta en porcentaje del annco del canvas
    -Y está en porcentaje del alto del canvas
    -Cualquier otra dimensión está en porcentaje del menor
     entre el alto y el ancho del canvas
    */
    private void crearObjetosLaboratorio() {

        /*
          coordenadas iniciales
          de puntos básicos y
          dimensiones de los elementos
        */

        // borde
        float borde = CR.pcApxL(10);
        float largo = CR.pcApxL(70);

        //radio de las poleas
        radio= CR.pcApxL(5);
        //almacenar valor del radio
        AlmacenDatosRAM.radio= radio;



        //coordenadas de las poleas
        //abscisa y ordenada del centro de la polea 1

        xp1=CR.pcApxX(0) + largo/2 + radio*0.8f;
        yp1=CR.pcApxY(60)-CR.pcApxL(70)/2-borde-radio*0.8f;
        //abscisa y ordenada del centro de la polea 2
        xp2= CR.pcApxX(0) - largo/2 - radio*0.8f;;
        yp2= CR.pcApxY(60)-CR.pcApxL(70)/2-borde-radio*0.8f;


        //dimensiones de cada masa: m1 y m2

        ancho_bloque_m1 = 0.2f * m1 * radio;
        alto_bloque_m1 = 0.1f * m1 * radio;
        AlmacenDatosRAM.ancho_bloque_m1 = ancho_bloque_m1;
        AlmacenDatosRAM.alto_bloque_m1 = alto_bloque_m1;



        ancho_bloque_m2 = 0.2f * m2 * radio;
        alto_bloque_m2 = 0.1f * m2 * radio;
        AlmacenDatosRAM.ancho_bloque_m2 = ancho_bloque_m2;
        AlmacenDatosRAM.alto_bloque_m2 = alto_bloque_m2;


        //coordenadas de las masas
        //abscisa y ordenada del centro de m1
        x1_pixeles= xp2-radio;
        y1_pixeles= CR.pcApxY(50);
        //almacenar las coordenadas iniciales de m1
        AlmacenDatosRAM.x1_en_pixeles= x1_pixeles;
        AlmacenDatosRAM.yi1_en_pixeles = y1_pixeles;

        //abscisa y ordenada del centro de m2
        x2_pixeles= xp1;
        y2_pixeles= CR.pcApxY(50)+3f*radio;
        //almacenar las coordenadas iniciales de m2
        AlmacenDatosRAM.x2_en_pixeles= x2_pixeles;
        AlmacenDatosRAM.yi2_en_pixeles = y2_pixeles;

        //abscisa y ordenada del centro de la polea 3
        xp3 = AlmacenDatosRAM.x2_en_pixeles;
        yp3 = AlmacenDatosRAM.yi2_en_pixeles-3f*radio;

//        /*
//        Creación de objetos físicos y dibujo del
//        estado inicial de la escena física
//       */
        //tres poleas
        //polea 1 (polea azul)
        polea_1=new Polea(xp1,yp1,radio);
        polea_1.setColor(Color.BLUE);
        polea_1.setGrosorLinea(CR.pcApxL(0.5f));
        polea_1.setSoportePolea(true);
        polea_1.rotarEje(45);
        objetos[5]=polea_1;


        //polea 2 (polea roja)
        polea_2=new Polea(xp2,yp2,radio);
        polea_2.setColor(Color.RED);
        polea_2.setGrosorLinea(CR.pcApxL(0.5f));
        polea_2.setSoportePolea(true);
        polea_2.rotarEje(-45);
        objetos[6]=polea_2;

        //polea 3 (polea verde)
        polea_3=new Polea(xp3,yp3,radio);
        polea_3.setColor(Color.GREEN);
        polea_3.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[7]=polea_3;



        //4  cuerdas
        cuerda_1=new Cuerda(xp1,yp1-radio, xp2,yp2-radio);
        cuerda_1.setColor(Color.BLACK);
        cuerda_1.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[0]=cuerda_1;

        cuerda_2=new Cuerda(xp2-radio,yp2,xp2-radio,y1_pixeles);
        cuerda_2.setColor(Color.BLACK);
        cuerda_2.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[1]=cuerda_2;

        cuerda_3=new Cuerda(xp1+radio,yp1,xp1+radio,yp3);
        cuerda_3.setColor(Color.BLACK);
        cuerda_3.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[2]=cuerda_3;

        cuerda_4=new Cuerda(xp3-radio,yp2+radio,xp3-radio,yp3);
        cuerda_4.setColor(Color.BLACK);
        cuerda_4.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[3]=cuerda_4;

        cuerda_5=new Cuerda(xp3,yp3+radio*1.2f,x2_pixeles,y2_pixeles);
        cuerda_5.setColor(Color.BLACK);
        cuerda_5.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[4]=cuerda_5;



        //2 masas
        //masa 2
        masa_2=new Masa(x2_pixeles,y2_pixeles,ancho_bloque_m2,alto_bloque_m2);
        masa_2.setColor(Color.RED);
        masa_2.setColorMarca(Color.BLACK);
        masa_2.setMarca("M2");
        objetos[8]=masa_2;


        //masa 1
        masa_1=new Masa(x1_pixeles,y1_pixeles,ancho_bloque_m1,alto_bloque_m1);
        masa_1.setColor(Color.GREEN);
        masa_1.setColorMarca(Color.BLACK);
        masa_1.setMarca("M1");
        objetos[9]=masa_1;


        //tres flechas
        //eje y
        flecha_y=new Flecha(xp1+1.5f*radio,yp2, CR.pcApxL(10));
        flecha_y.rotar(90);
        objetos[11]=flecha_y;

        //eje x

        flecha_x=new Flecha(xp1+1.5f*radio,yp2, CR.pcApxL(2));
        objetos[12]=flecha_x;


        //marcas de lo ejes
        //despliega el nombre del Eje y
        marca=new Marca("y",xp1+1.8f*radio,yp2+CR.pcApxL(10));
        marca.setColor(Color.BLACK);
        marca.setTamano(CR.pcApxL(3f));
        objetos[15]=marca;
        //despliega el nombre del Eje y
        marca=new Marca("x",xp1+1.5f*radio,yp2-radio*0.25f);
        marca.setColor(Color.BLACK);
        marca.setTamano(CR.pcApxL(3f));
        objetos[16]=marca;

        soporte1=new CuerpoRectangular(CR.pcApxX(0),CR.pcApxY(60),CR.pcApxL(50),CR.pcApxL(70));
        soporte1.setColor(Color.rgb(242,194,27));
        objetos[17]=soporte1;

        soporte2=new CuerpoRectangular(CR.pcApxX(0),CR.pcApxY(85),CR.pcApxL(100),borde);
        soporte2.setColor(Color.rgb(242,194,27));
        objetos[18]=soporte2;

        soporte3=new CuerpoRectangular(CR.pcApxX(0),CR.pcApxY(60)-CR.pcApxL(70)/2-borde/2,largo,borde);
        soporte3.setColor(Color.rgb(242,194,27));
        objetos[19]=soporte3;


        //desplegar la escena inicial
        pizarra.setEstadoEscena(objetos);


    }


    /*
    Cambia el estado de movimiento de los cuerpos rígidos
   -X esta en porcentaje del ancho del canvas
   -Y está en porcentaje del alto del canvas
   -Cualquier otra dimensión está en porcentaje del menor
    entre el alto y el ancho del canvas
   */
    public void cambiarEstadosEscenaPizarra() {

         /*
          variables necesarias para actualizar la
          escena física.
         */


        /*
         Coordenadas de los centros de las masas:

         Recoge los valores y1 y y2 calculados
         en con la clase ModeloFisico.

         Los valores x1 y x2 se mantienen constantes
         y fueron asignados en la clase ActividadPrincipal
         */

        float x1_en_pixeles = AlmacenDatosRAM.x1_en_pixeles;
        float y1_en_pixeles =  AlmacenDatosRAM.y1_en_pixeles;

        float x2_en_pixeles = AlmacenDatosRAM.x2_en_pixeles;
        float y2_en_pixeles = AlmacenDatosRAM.y2_en_pixeles;

        /*
         Desplazamiento angular de las poleas:

         Recoge los valores de teta_1 y teaa_2
         calculados con la clase ModeloFisico
         */
        float teta_1 =AlmacenDatosRAM.teta_1;
        float teta_3 = AlmacenDatosRAM.teta_3;

        /*
          Coordenadas de la polea 2.
          La polea 1 sólo rota

         */
        float xp3_en_pixeles = xp3;
        float yp3_en_pixeles = yp3 - 3 * radio;

        /*
          Ahora sí, actualizar la posición de los
          objetos que se mueven
        */
        //mover las poleas
        //mover polea_1
        polea_1.mover(teta_1);
        //mover polea_2
        polea_2.mover(teta_1);
        //mover polea_3
        polea_3.mover(0, AlmacenDatosRAM.desplazamiento_m2_en_pixeles, teta_3);



        //mover masa 1
        masa_1.mover(0,AlmacenDatosRAM.desplazamiento_m1_en_pixeles);
        masa_2.mover(0, AlmacenDatosRAM.desplazamiento_m2_en_pixeles);


        //mover la cuerda 2

        cuerda_2.setPosicionFinal(xp2-radio,y1_en_pixeles);

        //mover la cuerda 3
        yp3_en_pixeles = yp3 + AlmacenDatosRAM.desplazamiento_m2_en_pixeles;
        cuerda_3.setPosicionFinal(xp1+radio,yp3_en_pixeles);

        //mover la cuerda 4
        cuerda_4.setPosicionFinal(xp3 - radio, yp3_en_pixeles );

        //mover la cuerda 5
        cuerda_5.setPosicionInicial(xp3,yp3_en_pixeles+radio*1.2f);
        cuerda_5.setPosicionFinal(x2_en_pixeles,y2_en_pixeles);

    }




    private void actualizarValoresIniciales(){


        AlmacenDatosRAM.m1=m1;
        AlmacenDatosRAM.m2=m2;


        float origenY_en_metros = 0.1f;
        //almacenar
        AlmacenDatosRAM.origenY_en_metros = origenY_en_metros;


        //condiciones iniciales de posición
        AlmacenDatosRAM.yi1_en_metros = 0.602f;
        AlmacenDatosRAM.yi2_en_metros = 0.602f;

        masa_1.setAlto(0.1f * m1 * radio);
        masa_1.setLargo(0.2f * m1 * radio);
        AlmacenDatosRAM.ancho_bloque_m1 = 0.2f * m1 * radio;
        AlmacenDatosRAM.alto_bloque_m1 = 0.1f * m1 * radio;

        masa_2.setAlto(0.1f * m2 * radio);
        masa_2.setLargo(0.2f * m2 * radio);
        AlmacenDatosRAM.ancho_bloque_m2 = 0.2f * m2 * radio;
        AlmacenDatosRAM.alto_bloque_m2 = 0.1f * m2 * radio;

    }



}

