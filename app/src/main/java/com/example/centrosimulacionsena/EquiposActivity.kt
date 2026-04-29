package com.example.centrosimulacionsena

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class EquiposActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_equipos)

        // Activamos la toolbar verde del SENA
        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
    }

    // Cargamos el menú superior
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_superior, menu)
        return true
    }

    // Navegación entre pantallas
    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        when (item.itemId) {

            R.id.inicio -> startActivity(Intent(this, HomeActivity::class.java))
            R.id.acerca -> startActivity(Intent(this, AcercaActivity::class.java))
            R.id.servicios -> startActivity(Intent(this, ServiciosActivity::class.java))
            R.id.simulaciones -> startActivity(Intent(this, SimulacionesActivity::class.java))
            R.id.contacto -> startActivity(Intent(this, ContactoActivity::class.java))

            R.id.ajustes -> {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        return true
    }
}