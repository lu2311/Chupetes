package com.example.aplicacion.ui


import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacion.R
import com.example.aplicacion.model.Venta

class VentasAdapter(private var lista: List<Venta>) :
    RecyclerView.Adapter<VentasAdapter.ViewHolder>() {

    fun actualizar(nueva: List<Venta>) {
        lista = nueva
        notifyDataSetChanged()
    }

    class ViewHolder(v: View) : RecyclerView.ViewHolder(v) {
        val nombre: TextView = v.findViewById(R.id.tvNombre)
        val medio: TextView = v.findViewById(R.id.tvMedio)
        val cantidad: TextView = v.findViewById(R.id.tvCantidad)
        val dinero: TextView = v.findViewById(R.id.tvDinero)
        val fecha: TextView = v.findViewById(R.id.tvFecha)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val v = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_venta, parent, false)
        return ViewHolder(v)
    }

    override fun getItemCount() = lista.size

    override fun onBindViewHolder(h: ViewHolder, pos: Int) {
        val v = lista[pos]
        h.nombre.text = v.nombre
        h.medio.text = v.medioPago
        h.cantidad.text = v.cantidad.toString()
        h.dinero.text = "S/ ${v.dinero}"
        h.fecha.text = v.fecha.substring(0, 10)
    }
}
