package com.example.registro_actividad.model


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.registro_actividad.R
import kotlin.random.Random

class Activity(
    val items: MutableList<ActivitySession> = mutableListOf()

): RecyclerView.Adapter<Activity.VH>() {
    class VH(itemView: View):RecyclerView.ViewHolder(itemView) {
        //Aqui van los elementos del item
        val nombreActividad = itemView.findViewById<TextView>(R.id.tvNombreActividad)
        val duracionActividad = itemView.findViewById<TextView>(R.id.tvDuracionActividad)
        val fechaHoraActividad = itemView.findViewById<TextView>(R.id.tvFechaHora)
        val activityType = itemView.findViewById<TextView>(R.id.tvTipoActividad)
        //Una vez que ya tengamos todos los items

    }

      override fun onCreateViewHolder(parent: ViewGroup,viewType:Int):VH{ //Aquí vamos a crear la vista del RecycleView e indicarle que item tiene que coger
             val view= LayoutInflater.from(parent.context).inflate(
                 R.layout.actividad_item,
                    parent,
                    false
             )
            return VH(view)
        }


    override fun onBindViewHolder(holder: VH, position: Int) {  //Aquí es donde vamos a introducir todo lo que se verá en RecycleView
         val item=items[position]
          holder.nombreActividad.text=item.actividad
          holder.duracionActividad.text="${item.duracion} minutos"
           holder.fechaHoraActividad.text=item.getFormattedTime()
           holder.activityType.text=item.getActivityType()

    }

    override fun getItemCount():Int=items.size  //Aquí tiene en cuenta el tamaño de la lista,para después limpiarlo y poder añadir nuevos elementos

    fun submitList(newItems:List<ActivitySession>){
         items.clear()
            items.addAll(newItems)

            notifyDataSetChanged()

    }

}