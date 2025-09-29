package com.curso_simulaciones.micuadragesimaapp.utilidades;

import android.content.Context;

public class Termohigrometro  extends GaugeSimple{



    public Termohigrometro(Context context){
        super(context);
        this.setRango(0,100);
        this.setRango2(-30,50);
        this.setUnidades("% HR");
        this.setUnidades2("°C");
    }


}
