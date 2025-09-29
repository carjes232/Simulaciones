package com.curso_simulaciones.misegundoexamenapp;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.curso_simulaciones.misegundoexamenapp.objetos_laboratorio.Bala;
import com.curso_simulaciones.misegundoexamenapp.vista.CR;
import com.curso_simulaciones.misegundoexamenapp.vista.Pizarra;

public class ActividadPrincipalMiSegundoExamenApp extends Activity implements Runnable {
    //dimensiones de pantalla
    private float ancho_pantalla, alto_pantalla;
    //Pizarra para dibujar
    private Pizarra pizarra;
    //objetos dibujables para Pizarra
    //arreglo que permite contener 10 balas
    private Bala[] balas  = new Bala[10];
    //período de muestreo en mislisegucnos
    private long periodo_muestreo = 50;
    private float tiempo;
    //hilo responsable de controlar la animación
    private Thread hilo;


    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        /*
        llamada al método para crear los elementos de la
        interfaz gráfica de usuario (GUI)
        */
        crearElementosGui();

        /*
        para informar cómo se debe adaptar la GUI a la pantalla del dispositivo
        */
        ViewGroup.LayoutParams parametro_layout_principal = new ViewGroup.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT);

        /*
        pegar al contenedor la GUI:
        en el argumento se está llamando al método crearGui()
        */
        this.setContentView(crearGui(), parametro_layout_principal);

        /*
         las balas con responsividad se crearan dentro
         del hilo con el fin de garantizar que las dimensiones
         de la pizarra donde se desplegarán con responsividad
         tenga ya dimensiones no nulas
         */
        //hilo que administra la animación
        hilo = new Thread(this);
        hilo.start();

    }


    //crear los objetos de la interfaz gráfica de usuario (GUI)
    private void crearElementosGui() {

        //crear pizarra sabiendo de antemano sus dimensiones
        pizarra = new Pizarra(this);
        pizarra.setBackgroundColor(Color.WHITE);
    }



    //organizar la distribución de los objetos de de la GUI usando administradores de diseño
    private LinearLayout crearGui() {

        //el inear principal
        LinearLayout linearPrincipal = new LinearLayout(this);
        linearPrincipal.setOrientation(LinearLayout.VERTICAL);
        linearPrincipal.setBackgroundColor(Color.BLACK);
        linearPrincipal.setWeightSum(10.0f);


        //linear secundario arriba
        LinearLayout linearArriba = new LinearLayout(this);



        //linear secundario abajo
        LinearLayout linearAbajo = new LinearLayout(this);
        linearAbajo.setBackgroundColor(Color.YELLOW);


        //pegar linearArriba al princial
        LinearLayout.LayoutParams parametrosPegadoArriba = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametrosPegadoArriba.weight = 8.5f;
        parametrosPegadoArriba.setMargins(50,50,50,50);
        linearPrincipal.addView(linearArriba, parametrosPegadoArriba);


        //pegar linearAbajo al princial
        LinearLayout.LayoutParams parametrosPegadoAbajo = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0);
        parametrosPegadoAbajo.weight = 1.5f;
        linearPrincipal.addView(linearAbajo, parametrosPegadoAbajo);


        //pegar pizarra a linearArriba
        linearArriba.addView(pizarra);


        return linearPrincipal;

    }


    @Override
    public void run() {

        boolean ON =true;

        //hilo sin fin
        while (true) {

            try {
                Thread.sleep(periodo_muestreo);
            } catch (InterruptedException e) {
                e.printStackTrace();

            }

            /*
            hacer la creación de las balas con
            responsividad SÓLO cuando se garantice que la
            GUI se conformó completamente con el fin de que
            las dimensiones de la pizarra NO SEAN NULAS.
            */
            if(pizarra.getWidth()!=0&& ON==true) {
                crearBalasConResponsividad();
                ON=false;
            }

            //ya creadas las balas con responsividad hacer efectiva la animación
            if (ON==false) {
                tiempo = tiempo + 0.05f;
                //cambio de estado de la escena física en la pizarra
                cambiarEstadosEscenaPizarra(tiempo);
            }


        }

    }

    private void crearBalasConResponsividad(){

        CR.anchoPizarra = pizarra.getWidth();
        CR.altoPizarra = pizarra.getHeight();
        crearObjetosLaboratorio();

    }

    /*Crea los objetos cuerpo rígido con su estado inicial*/
    private void crearObjetosLaboratorio() {


        //parametros
        float x_c = CR.pcApxX(0);
        float y_c = CR.pcApxY(0);
        float largoBara = CR.pcApxL(50);
        float anchoBara = CR.pcApxL(2);
        float radioExt = CR.pcApxL(10);
        float radioInt = CR.pcApxL(5);

        //balas 1
        balas[0] = new Bala(x_c,y_c, largoBara,
         anchoBara,  radioExt,  radioInt);
        balas[0].setColores(Color.CYAN, Color.BLUE, Color.BLACK,
        Color.RED, Color.GREEN);


        //centro de las balas
        x_c = CR.pcApxX(100);
        y_c = CR.pcApxY(0);
        largoBara = CR.pcApxL(60);
        anchoBara = CR.pcApxL(3);
        radioExt = CR.pcApxL(12);
        radioInt = CR.pcApxL(7);

        //balas 2
        balas[1] = new Bala(x_c,y_c, largoBara,
                anchoBara,  radioExt,  radioInt);
        balas[1].setColores(Color.BLACK, Color.GREEN, Color.CYAN,
                Color.RED, Color.BLUE);

        x_c = CR.pcApxX(0);
        y_c = CR.pcApxY(100);
        largoBara = CR.pcApxL(15);
        anchoBara = CR.pcApxL(1);
        radioExt = CR.pcApxL(3);
        radioInt = CR.pcApxL(2);

        //balas 3
        balas[2] = new Bala(x_c,y_c, largoBara,
                anchoBara,  radioExt,  radioInt);
        balas[2].setColores(Color.BLUE, Color.GREEN, Color.RED,
                Color.CYAN, Color.BLACK);

        x_c = CR.pcApxX(100);
        y_c = CR.pcApxY(100);
        largoBara = CR.pcApxL(15);
        anchoBara = CR.pcApxL(1);
        radioExt = CR.pcApxL(5);
        radioInt = CR.pcApxL(3);

        //balas 4
        balas[3] = new Bala(x_c,y_c, largoBara,
                anchoBara,  radioExt,  radioInt);
        balas[3].setColores(Color.GREEN, Color.BLUE, Color.RED,
                Color.CYAN, Color.BLACK);

        x_c = CR.pcApxX(50);
        y_c = CR.pcApxY(50);
        largoBara = CR.pcApxL(50);
        anchoBara = CR.pcApxL(2);
        radioExt = CR.pcApxL(10);
        radioInt = CR.pcApxL(5);

        //balas 5
        balas[4] = new Bala(x_c,y_c, largoBara,
                anchoBara,  radioExt,  radioInt);


        x_c = CR.pcApxX(0);
        y_c = CR.pcApxY(75);
        largoBara = CR.pcApxL(40);
        anchoBara = CR.pcApxL(2);
        radioExt = CR.pcApxL(8);
        radioInt = CR.pcApxL(4);

        //balas 6
        balas[5] = new Bala(x_c,y_c, largoBara,
                anchoBara,  radioExt,  radioInt);
        balas[5].setColores(Color.BLACK, Color.BLUE, Color.RED,
                Color.CYAN, Color.WHITE);

        x_c = CR.pcApxX(0);
        y_c = CR.pcApxY(25);
        largoBara = CR.pcApxL(20);
        anchoBara = CR.pcApxL(1);
        radioExt = CR.pcApxL(5);
        radioInt = CR.pcApxL(3);

        //balas 7
        balas[6] = new Bala(x_c,y_c, largoBara,
                anchoBara,  radioExt,  radioInt);
        balas[6].setColores(Color.BLUE, Color.GREEN, Color.RED,
                Color.CYAN, Color.WHITE);

        pizarra.setEstadoEscena(balas);

    }




    /*
    Cambia el estado de los objetos bala y lo comunica a pizarra
    */
    private void cambiarEstadosEscenaPizarra(float tiempo) {

        //balas girando 2 velocidades

        float teta = 50f * tiempo;//ecuación MCU
        float teta_2 = 100f * tiempo;//ecuación MCU



        //desplazamientos traslaccionales

        float desplazamiento_x = CR.pcApxX(5*tiempo);
        float desplazamiento_y = 0;




        //mover las balas

        balas[0].moverBala(teta);
        balas[1].moverBala(teta_2);
        balas[2].moverBala(teta);
        balas[3].moverBala(teta_2);
        balas[4].moverBala(teta);
        balas[5].moverBala(desplazamiento_x,desplazamiento_y);
        balas[6].moverBala(desplazamiento_x,desplazamiento_y,teta_2);


    }
}
