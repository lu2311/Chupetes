package com.example.aplicacion.ui

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacion.R
import com.example.aplicacion.model.Inventario
import com.example.chupetesapp.data.InventarioDAO

class InventarioAdapter(
    private var lista: MutableList<Inventario>,
    private val dao: InventarioDAO
) : RecyclerView.Adapter<InventarioAdapter.ViewHolder>() {

    fun actualizar(nuevaLista: List<Inventario>) {
        lista.clear()
        lista.addAll(nuevaLista)
        notifyDataSetChanged()
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val tvSabor: TextView = view.findViewById(R.id.tvSabor)
        var etCantidad: EditText = view.findViewById(R.id.tvCantidad)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_inventario, parent, false)
        return ViewHolder(view)
    }

    override fun getItemCount() = lista.size

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val item = lista[position]

        holder.tvSabor.text = item.sabor
        holder.etCantidad.setText(item.cantidad.toString())
        holder.etCantidad.isEnabled = false

        // 🔹 PULSACIÓN LARGA PARA EDITAR
        holder.etCantidad.setOnLongClickListener {
            holder.etCantidad.isEnabled = true
            holder.etCantidad.requestFocus()
            holder.etCantidad.selectAll()
            true
        }

        // 🔹 CUANDO TERMINA DE EDITAR
        holder.etCantidad.setOnFocusChangeListener { _, hasFocus ->
            if (!hasFocus) {
                val nuevaCantidad = holder.etCantidad.text.toString().toIntOrNull()
                if (nuevaCantidad != null && nuevaCantidad != item.cantidad) {
                    dao.actualizarCantidad(item.sabor, nuevaCantidad)
                    item.cantidad = nuevaCantidad
                }
                holder.etCantidad.isEnabled = false
            }
        }
    }
}
