package com.example.chupetesapp.ui.inventario

import android.app.AlertDialog
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.aplicacion.R
import com.example.aplicacion.data.VentasDAO
import com.example.aplicacion.ui.InventarioAdapter
import com.example.chupetesapp.data.InventarioDAO

class InventarioFragment : Fragment(R.layout.fragment_inventario) {

    private lateinit var inventarioDAO: InventarioDAO
    private lateinit var ventasDAO: VentasDAO
    private lateinit var adapter: InventarioAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        inventarioDAO = InventarioDAO(requireContext())
        ventasDAO = VentasDAO(requireContext())

        val rv = view.findViewById<RecyclerView>(R.id.rvInventario)
        val spinner = view.findViewById<Spinner>(R.id.spSabor)
        val etCantidad = view.findViewById<EditText>(R.id.etCantidad)
        val btnInsertar = view.findViewById<Button>(R.id.btnInsertar)
        val btnRegistrarCompra = view.findViewById<Button>(R.id.btnRegistrarCompra)

        // RecyclerView
        adapter = InventarioAdapter(
            inventarioDAO.obtenerInventario().toMutableList(),
            inventarioDAO
        )
        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = adapter

        // Spinner sabores
        val sabores = listOf("Maracuya", "Fresa", "Chocolate", "Leche")
        spinner.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            sabores
        )

        // Agregar stock
        btnInsertar.setOnClickListener {
            val sabor = spinner.selectedItem.toString()
            val cantidad = etCantidad.text.toString().toIntOrNull()

            if (cantidad == null || cantidad <= 0) {
                Toast.makeText(requireContext(), "Cantidad inválida", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            inventarioDAO.agregarCantidad(sabor, cantidad)
            adapter.actualizar(inventarioDAO.obtenerInventario())
            etCantidad.text.clear()
        }

        // Registrar compra (ventas)
        btnRegistrarCompra.setOnClickListener {
            mostrarDialogoCompra()
        }
    }

    private fun mostrarDialogoCompra() {
        val dialog = AlertDialog.Builder(requireContext())
        val dv = layoutInflater.inflate(R.layout.dialog_compra, null)

        val spSabor = dv.findViewById<Spinner>(R.id.spSabor)
        val sabores = arrayOf("Maracuyá", "Fresa", "Chocolate", "Leche")
        spSabor.adapter = ArrayAdapter(
            requireContext(),
            android.R.layout.simple_spinner_dropdown_item,
            sabores
        )

        dialog.setView(dv)
        dialog.setPositiveButton("Registrar") { _, _ ->
            val nombre = dv.findViewById<EditText>(R.id.edtNombre).text.toString()
            val cantidad = dv.findViewById<EditText>(R.id.edtCantidad).text.toString().toIntOrNull()
            val dinero = dv.findViewById<EditText>(R.id.edtDinero).text.toString().toDoubleOrNull()
            val medio = dv.findViewById<Spinner>(R.id.spPago).selectedItem.toString()
            val sabor = spSabor.selectedItem.toString()

            if (cantidad == null || dinero == null || nombre.isEmpty()) {
                Toast.makeText(requireContext(), "Datos inválidos", Toast.LENGTH_SHORT).show()
                return@setPositiveButton
            }

            ventasDAO.insertar(nombre, sabor, cantidad, dinero, medio)
            inventarioDAO.descontarStock(sabor, cantidad)
            adapter.actualizar(inventarioDAO.obtenerInventario())
        }

        dialog.setNegativeButton("Cancelar", null)
        dialog.show()
    }
}
