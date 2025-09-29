package com.curso_simulaciones.mivigesimasegundaapp.controlador;

import android.app.Activity;
import android.graphics.Color;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.LinearLayout;

import com.curso_simulaciones.mivigesimasegundaapp.datos.AlmacenDatosRAM;
import com.curso_simulaciones.mivigesimasegundaapp.vista.CR;
import com.curso_simulaciones.mivigesimasegundaapp.vista.Pizarra;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Cuerda;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.CuerpoRectangular;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Masa;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.ObjetoLaboratorio;
import com.curso_simulaciones.simulphysics.objetos_laboratorio.Polea;


public class ActividadControladora extends Activity {

    private Pizarra pizarra;

    private Masa masa_1, masa_2;
    private Polea polea_1, polea_2, polea_3;
    private CuerpoRectangular barra, soporte1, soporte2;
    private Cuerda cuerda_1, cuerda_2, cuerda_3, cuerda_4, cuerda_5, cuerda_6;

    private ObjetoLaboratorio[] objetos = new ObjetoLaboratorio[20];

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


    }//fin onCreate

    /*Método auxiliar para asuntos de resolución*/
    private void gestionarResolucion() {

        /*
        Según el diseño de la GUI se puede anticipar cuál es la
        dimensión de la pizarra. En este caso es el 100% del ancho
        de la pantalla y el 100% del alto de la misma
        */
        CR.anchoPizarra = AlmacenDatosRAM.ancho_pantalla;
        CR.altoPizarra = AlmacenDatosRAM.alto_pantalla;

    }

    /*método responsable de la creación de los elementos de la GUI*/
    private void crearElementosGUI() {


        //crear pizarra sabiendo de antemano sus dimensiones
        pizarra = new Pizarra(this);
        pizarra.setBackgroundColor(Color.WHITE);

        crearObjetosLaboratorio();


    }//fin crearElementosGUI

    /*método responsable de administrar el diseño de la GUI*/
    private LinearLayout crearGUI() {

        //el linear principal
        LinearLayout linear_principal = new LinearLayout(this);
        linear_principal.setOrientation(LinearLayout.VERTICAL);


        //pegar pizarra a linearArriba
        linear_principal.addView(pizarra);

        return linear_principal;

    }//fin crearGUI
    /*
   Crea los objetos cuerpo rígido con su estado inicia
   -X esta en porcentaje del annco del canvas
   -Y está en porcentaje del alto del canvas
   -Cualquier otra dimensión está en porcentaje del menor
    entre el alto y el ancho del canvas
   */
    private void crearObjetosLaboratorio() {
        /*
          Coordenadas de puntos básicos y
          dimensiones de los elementos
         */
        //radio de las poleas
        float radio= CR.pcApxL(5);

        //dimensiones de cada masa: m1 y m2
        float ancho_bloque_m1= 2.5f*radio;
        float alto_bloque_m1= 2*radio;

        float ancho_bloque_m2= 3*radio;
        float alto_bloque_m2= 1.5f*radio;

        //abscisa y ordenada del centro de la masa 1
        float x1= CR.pcApxX(35)-alto_bloque_m1/2;
        float y1= CR.pcApxY(15f)-alto_bloque_m1/2;

        //coordenadas de las poleas
        //abscisa y ordenada del centro de la polea 1
        float xp1=CR.pcApxX(35)+CR.pcApxL(54/2)+0.8f*radio;
        float yp1=CR.pcApxY(15f-3.75f);
        //abscisa y ordenada del centro de la polea 2
        float xp2=xp1+2*radio;
        float yp2= CR.pcApxY(36f);
        //abscisa y ordenada del centro de la polea 3
        float xp3=xp2+1*radio;
        float yp3= CR.pcApxY(56f);

        //abscisa y ordenada del centro de la masa 2
        float x2= xp3;
        float y2=CR.pcApxY(75.3f);

        //6  cuerdas
        cuerda_1=new Cuerda(xp1,yp1-radio, x1,yp1-radio);
        cuerda_1.setColor(Color.BLACK);
        cuerda_1.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[0]=cuerda_1;

        cuerda_2=new Cuerda(xp1+radio,yp1,xp2-radio,yp2);
        cuerda_2.setColor(Color.BLACK);
        cuerda_2.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[1]=cuerda_2;

        cuerda_3=new Cuerda(xp2,yp2+radio+radio*0.2f,xp3-radio,yp3);
        cuerda_3.setColor(Color.BLACK);
        cuerda_3.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[2]=cuerda_3;

        cuerda_4=new Cuerda(xp3+radio,yp3,xp3+radio,CR.pcApxY(0));
        cuerda_4.setColor(Color.BLACK);
        cuerda_4.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[3]=cuerda_4;

        cuerda_5=new Cuerda(xp2+radio,yp2,xp2+radio,CR.pcApxY(0));
        cuerda_5.setColor(Color.BLACK);
        cuerda_5.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[4]=cuerda_5;

        cuerda_6=new Cuerda(xp3,yp3+radio+radio*0.2f,xp3,y2);
        cuerda_6.setColor(Color.BLACK);
        cuerda_6.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[5]=cuerda_6;




        //polea 1 (polea azul)
        polea_1=new Polea(xp1,yp1,radio);
        polea_1.setColor(Color.BLUE);
        polea_1.setGrosorLinea(CR.pcApxL(0.5f));
        polea_1.setSoportePolea(true);
        polea_1.rotarEje(45);
        objetos[6]=polea_1;

        //polea 2 (polea roja)
        polea_2=new Polea(xp2,yp2,radio);
        polea_2.setColor(Color.RED);
        polea_2.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[7]=polea_2;

        //polea 3 (polea verde)
        polea_3=new Polea(xp3,yp3,radio);
        polea_3.setColor(Color.GREEN);
        polea_3.setGrosorLinea(CR.pcApxL(0.5f));
        objetos[8]=polea_3;

        //masa 1
        masa_1=new Masa(x1,y1,ancho_bloque_m1,alto_bloque_m1);
        masa_1.setColor(Color.RED);
        masa_1.setColorMarca(Color.BLACK);
        masa_1.setMarca("M1");
        objetos[9]=masa_1;

        //masa 2
        masa_2=new Masa(x2,y2,ancho_bloque_m2,alto_bloque_m2);
        masa_2.setColor(Color.RED);
        masa_2.setColorMarca(Color.BLACK);
        masa_2.setMarca("M2");
        objetos[10]=masa_2;



        //barra superior que sostiene el sistem
        barra=new CuerpoRectangular(xp3+radio,CR.pcApxY(0),CR.pcApxL(25f),CR.pcApxL(4f));
        barra.setColor(Color.rgb(242,194,27));
        objetos[11]=barra;

        soporte1=new CuerpoRectangular(CR.pcApxX(35),CR.pcApxY(57.5f),CR.pcApxL(54),CR.pcApxL(85));
        soporte1.setColor(Color.rgb(242,194,27));
        objetos[12]=soporte1;

        soporte2=new CuerpoRectangular(CR.pcApxX(35)+CR.pcApxL(54)/2+CR.pcApxL(38)/2,CR.pcApxY(96.4f),CR.pcApxL(38),CR.pcApxL(7.12f));
        soporte2.setColor(Color.rgb(242,194,27));
        objetos[13]=soporte2;

        //desplegar la escena inicial
        pizarra.setEstadoEscena(objetos);

    }
}
