package com.example.aplicacion.ui

import android.os.Bundle
import android.view.View
import android.widget.TextView
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.aplicacion.R
import com.example.aplicacion.data.VentasDAO
import android.app.AlertDialog
import android.widget.*
import androidx.recyclerview.widget.RecyclerView


class GananciasFragment : Fragment(R.layout.fragment_ganancias) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val dao = VentasDAO(requireContext())

        view.findViewById<TextView>(R.id.tvYape).text =
            "S/ ${dao.totalPorMedio("YAPE")}"

        view.findViewById<TextView>(R.id.tvEfectivo).text =
            "S/ ${dao.totalPorMedio("EFECTIVO")}"

        val rv = view.findViewById<RecyclerView>(R.id.rvVentas)
        val adapter = VentasAdapter(dao.obtenerVentasLista())

        rv.layoutManager = LinearLayoutManager(requireContext())
        rv.adapter = adapter

        view.findViewById<Button>(R.id.btnGastar).setOnClickListener {
            mostrarDialogoGastar(dao)
        }
    }

    private fun mostrarDialogoGastar(dao: VentasDAO) {
        val dv = layoutInflater.inflate(R.layout.dialog_gastar, null)

        val spMedio = dv.findViewById<Spinner>(R.id.spMedio)
        val etMonto = dv.findViewById<EditText>(R.id.etMonto)

        AlertDialog.Builder(requireContext())
            .setTitle("Gastar dinero")
            .setView(dv)
            .setPositiveButton("Aceptar") { _, _ ->
                val medio = spMedio.selectedItem.toString()
                val monto = etMonto.text.toString().toDoubleOrNull()

                if (monto == null || monto <= 0) {
                    Toast.makeText(requireContext(), "Monto inválido", Toast.LENGTH_SHORT).show()
                    return@setPositiveButton
                }

                dao.registrarGasto(medio, monto)

                // 🔄 refrescar totales
                view?.findViewById<TextView>(R.id.tvYape)?.text =
                    "S/ ${dao.totalPorMedio("YAPE")}"

                view?.findViewById<TextView>(R.id.tvEfectivo)?.text =
                    "S/ ${dao.totalPorMedio("EFECTIVO")}"
            }
            .setNegativeButton("Cancelar", null)
            .show()
    }
}
