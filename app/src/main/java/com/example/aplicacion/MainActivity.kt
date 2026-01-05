package com.example.aplicacion

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.aplicacion.ui.GananciasFragment
import com.example.chupetesapp.ui.inventario.InventarioFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottom = findViewById<BottomNavigationView>(R.id.bottomNav)

        cargarFragment(InventarioFragment())

        bottom.setOnItemSelectedListener {
            when (it.itemId) {
                R.id.nav_inventario -> cargarFragment(InventarioFragment())
                R.id.nav_ganancias -> cargarFragment(GananciasFragment())
            }
            true
        }
    }

    private fun cargarFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.container, fragment)
            .commit()
    }
}
