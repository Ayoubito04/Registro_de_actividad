package com.example.registro_actividad

import android.annotation.SuppressLint
import android.content.Intent
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.registro_actividad.model.Activity
import com.example.registro_actividad.model.ActivitySession


class MainActivity: AppCompatActivity() {
      private lateinit var rvList:RecyclerView
       private lateinit var etNombreActividad: EditText
         private lateinit var etDuracionActividad:EditText
         private lateinit var  adapter: Activity
         private  val SessionList:MutableList<ActivitySession> = mutableListOf()
      private  lateinit var btnSensor: Button

    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: android.os.Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.registro_actividad)
         //Aquí indicamos el adapter y el layout manager del RecyclerView
          etNombreActividad=findViewById<EditText>(R.id.etNombreActividad)
            etDuracionActividad=findViewById<EditText>(R.id.etDuracion)
            btnSensor=findViewById<Button>(R.id.btnSensor)
           rvList=findViewById<RecyclerView>(R.id.rvList)
            adapter= Activity()
             rvList.layoutManager= LinearLayoutManager(this)
            rvList.adapter=adapter

       //Una vez tengamos loselementos vamos a emepzar con la lógica y emepezaremos con el adapter
         val btnGuardar=findViewById<android.widget.Button>(R.id.btnGuardar)
          btnGuardar.setOnClickListener {
              SaveActivity()
          }
           btnSensor.setOnClickListener {
               val intent= Intent(this, ShakeActivity::class.java)
               //Ahora esto nos transportará a la segunda acytividad
               startActivity(intent)//Inicializamos la avctividad
           }




    }
    private fun SaveActivity(){
        val nombre=etNombreActividad
        val duracion=etDuracionActividad
        //Validamos que los campos no esten vacios
        if(nombre.text.isNotEmpty() && duracion.text.isNotEmpty()){
              val duracionInt=duracion.text.toString().toIntOrNull()?:0//Si no es un número le asignamos 0
            if(duracionInt==0 || duracionInt<0){
                Toast.makeText(this,"La duración debe ser un número válido",Toast.LENGTH_SHORT).show()
            }
              else{
                  val nuevaActividad=ActivitySession(
                        actividad=nombre.text.toString(),
                        duracion=duracionInt
                  )
                Log.d("MainActivity","Nueva actividad guardada: ${SessionList.size}")
                  SessionList.add(0,nuevaActividad)
                //Ahora ampliamos la lista paa poder añadir nuevos elementos en caso de querer guardar másç
                  Log.d("MainActivity","Lista de actividades actualizada: ${SessionList.size}")

                    adapter.submitList(SessionList)
                    //Limpiamos los campos
                    nombre.text.clear()
                    duracion.text.clear()

            }



        }

    }

}