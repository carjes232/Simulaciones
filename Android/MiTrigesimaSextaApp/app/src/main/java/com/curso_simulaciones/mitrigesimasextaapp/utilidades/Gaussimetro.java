package com.curso_simulaciones.mitrigesimasextaapp.utilidades;

import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorEvent;
import android.hardware.SensorEventListener;
import android.hardware.SensorManager;

import com.curso_simulaciones.mitrigesimasextaapp.datos.AlmacenDatosRAM;

public class Gaussimetro extends GaugeSimple implements SensorEventListener {

    private SensorManager sensorManager;
    private int componenteCampo = 4;

    public Gaussimetro(Context context) {
        super(context);
        //estado inicial
        setComponenteGaussimetro(componenteCampo);


    }


    public void setComponenteGaussimetro(int componenteCampo) {

        this.componenteCampo = componenteCampo;

        if (componenteCampo == 1) {
            this.setUnidades(" bx μT");
        }
        if (componenteCampo == 2){
            this.setUnidades(" by μT");
        }
        if (componenteCampo == 3){
            this.setUnidades(" bz μT");
        }
        if (componenteCampo == 4){
            this.setUnidades(" b μT");
        }

    }

    public void captarSensor(Context context) {

        //captamos el servicio del sensor
        sensorManager = (SensorManager) context.getSystemService(Context.SENSOR_SERVICE);
        sensorManager.registerListener(this, sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD), SensorManager.SENSOR_DELAY_FASTEST);

    }

    //se activa sólo cuando hay cambios
    public void onSensorChanged(SensorEvent event) {

        //en x
        float a = 0;
        float medida_x = 0;
        float medida_y = 0;
        float medida_z = 0;
        float medida = 0;

        medida_x = event.values[SensorManager.DATA_X];
        medida_y = event.values[SensorManager.DATA_Y];
        medida_z = event.values[SensorManager.DATA_Z];
        float resultado = medida_x * medida_x + medida_y * medida_y + medida_z * medida_z;
        a = (float) (Math.sqrt(resultado));

//        AlmacenDatosRAM.datos.clear();
//        AlmacenDatosRAM.datos.add(medida_x);
//        AlmacenDatosRAM.datos.add(medida_y);
//        AlmacenDatosRAM.datos.add(medida_z);
//        AlmacenDatosRAM.datos.add(a);




        if (componenteCampo == 1) {
            medida = medida_x;
            this.setUnidades(" bx μT");
            cambiarEscala(medida);
        }
        if (componenteCampo == 2){
            medida = medida_y;
            this.setUnidades(" by μT");
            cambiarEscala(medida);
        }
        if (componenteCampo == 3){
            medida = medida_z;
            this.setUnidades(" bz μT");
            cambiarEscala(medida);
        }
        if (componenteCampo == 4){
            medida = a;
            this.setUnidades(" b μT");
            cambiarEscala2(medida);
        }

        //un decimal
        medida = (float) (Math.round(medida * 10) / 10.0f);
        this.setMedida(medida);
        //almacenar dato actual
        AlmacenDatosRAM.datoActual = medida;

    }
    public void cambiarEscala(float medida) {

        float maximo = 100f;
        float minimo = -100f;
        float medidaa = Math.abs(medida);


        if (medidaa > 0 && ((medidaa < 100) ^ (medidaa == 100f))) {

            maximo = 100f;
            minimo = -100f;

        }

        if (medidaa > 100 && ((medidaa < 200) ^ (medidaa == 200f))) {

            maximo = 200f;
            minimo = -200f;

        }

        if (medidaa > 200 && ((medidaa < 500) ^ (medidaa == 500f))) {

            maximo = 500f;
            minimo = -500f;

        }

        if (medidaa > 500 && ((medidaa < 1000) ^ (medidaa == 1000f))) {

            maximo = 1000f;
            minimo = -1000f;

        }


        if (medidaa > 1000 && ((medidaa < 5000) ^ (medidaa == 5000f))) {

            maximo = 5000f;
            minimo = -5000f;

        }



        this.setRango(minimo, maximo);

    }

    public void cambiarEscala2(float medida) {

        float maximo = 100f;
        float minimo = 0f;

        if (medida > 0 && ((medida < 100) ^ (medida == 100f))) {

            maximo = 100f;
            minimo = 0f;

        }

        if (medida > 100 && ((medida < 200) ^ (medida == 200f))) {

            maximo = 200f;
            minimo = 100f;

        }

        if (medida > 200 && ((medida < 500) ^ (medida == 500f))) {

            maximo = 500f;
            minimo = 200f;

        }

        if (medida > 500 && ((medida < 1000) ^ (medida == 1000f))) {

            maximo = 1000f;
            minimo = 500f;

        }


        if (medida > 1000 && ((medida < 5000) ^ (medida == 5000f))) {

            maximo = 5000f;
            minimo = 1000f;

        }

        if (medida > 5000 && ((medida < 10000) ^ (medida == 10000f))) {

            maximo = 10000f;
            minimo = 5000f;

        }

        if (medida > 10000 && ((medida < 50000) ^ (medida == 50000f))) {

            maximo = 50000f;
            minimo = 10000f;

        }


        this.setRango(minimo, maximo);

    }

    @Override
    public void onAccuracyChanged(Sensor sensor, int accuracy) {

    }

}

