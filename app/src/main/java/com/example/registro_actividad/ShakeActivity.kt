package com.example.registro_actividad

import android.annotation.SuppressLint
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorListener
import android.hardware.SensorManager
import android.os.Bundle
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.constraintlayout.widget.ConstraintLayout

import kotlin.math.abs

class ShakeActivity: AppCompatActivity(), SensorEventListener {
    private lateinit var  ShakeLevel: TextView
    private lateinit var  ShakeTitle:TextView
    private lateinit var  ShakeValue:TextView
    private lateinit var  sensorManager: SensorManager
    private var accelerometro: Sensor?=null //Aquí declaramos una condiciona donde el acelerometro puede ser nulo
    private var lastAcceleration=0f //Aquí declaramos una variable para la última aceleración
    private var currentAcceleration=0f //Aquí la acceleracion actual
    private var shakeIntensity=0f //Aquí la intensidad del shake
    //Por el momento indicamos que es 0,porque el calor se va or incrementado conforme se vaya moviendo el dispositivo
    private  lateinit var  shakeLayout: LinearLayout

    private lateinit var  btnFinalizar: Button
    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.shake_actividad)

        //Una vez hecho la actividad visible,procedemos a inicializar los elementos
          ShakeValue=findViewById<TextView>(R.id.tvShakeValue)
         ShakeLevel=findViewById<TextView>(R.id.tvShakeLevel)
         shakeLayout=findViewById(R.id.shakeLayout)
            btnFinalizar=findViewById<Button>(R.id.btnFinalizar)
         sensorManager=getSystemService(SENSOR_SERVICE) as SensorManager
         accelerometro=sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
         currentAcceleration= SensorManager.GRAVITY_EARTH
         lastAcceleration= SensorManager.GRAVITY_EARTH


        //Este boton finalizará la actividad
         btnFinalizar.setOnClickListener {
                finish()
         }


    }
    @SuppressLint("ResourceAsColor")
    override fun onSensorChanged(event: SensorEvent) {  //Aquí se calculará la acceleración,donde se haremos uso de los tres ejes principales(x,y,z)
        if(event.sensor.type== Sensor.TYPE_ACCELEROMETER){
           val x=event.values[0]
            val y=event.values[1]
            val z=event.values[2]
            val acceleration=kotlin.math.sqrt(x*x + y*y + z*z).toFloat()  //Para determinar la aceleración es mediante la raiz de la suma de los cuadrados de cada uno de los ejes
            lastAcceleration=currentAcceleration
            currentAcceleration=acceleration
            //Ahora calculamosla intensidad que es la diferencia entre la aceleración actual y la última aceleración
            val delta=currentAcceleration - lastAcceleration
            shakeIntensity=abs(delta)
            ShakeValue.text=String.format("%.2f",shakeIntensity)
            val levelText = when{
                shakeIntensity<2f->{
                    shakeLayout.setBackgroundColor(R.color.green)
                    "Nivel:sin movimiento(hasta mi abuela es más fuerte)"
                }

                shakeIntensity<5f ->{
                    shakeLayout.setBackgroundColor(R.color.yellow)
                    "Nivel:Movimiento Suave"
                }
                shakeIntensity<8f ->{
                    shakeLayout.setBackgroundColor(R.color.red)
                    "Nivel:Movimiento Intenso"
                }
                else ->{
                    shakeLayout.setBackgroundColor(R.color.dark_red)
                    "Nivel:Movimiento Extremo"
                }

        }
            ShakeLevel.text=levelText
        }

    }



    override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {

    }

    override fun onResume() {
        super.onResume()
        accelerometro?.also { sensor ->
            sensorManager.registerListener(
                this, //La actividad actual,que está implementando el SensorEventListener
                  sensor,  //Aquí implementamos la velocidad de respuesta del sensor
                SensorManager.SENSOR_DELAY_UI //Vamos aimplementar la velocidad UI,que no es muy rápida,pero tampoco la más lenta

            )
        }
    }
    override fun onPause(){
        super.onPause()
        sensorManager.unregisterListener(this)
        //Aquí se pausa el sesnor para no gastar muchos recursos del dispositivo
    }

}