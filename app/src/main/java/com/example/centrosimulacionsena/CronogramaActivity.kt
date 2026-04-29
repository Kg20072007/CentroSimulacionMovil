package com.example.centrosimulacionsena

import android.content.Intent
import android.os.Bundle
import android.provider.CalendarContract
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class CronogramaActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_cronograma)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        val btnCalendario = findViewById<Button>(R.id.btnCalendario)

        // Este botón abre el calendario real del celular
        btnCalendario.setOnClickListener {
            val intent = Intent(Intent.ACTION_INSERT)
            intent.data = CalendarContract.Events.CONTENT_URI
            intent.putExtra(CalendarContract.Events.TITLE, "Uso ambiente Simulación SENA")
            intent.putExtra(CalendarContract.Events.DESCRIPTION, "Práctica de signos vitales")
            intent.putExtra(CalendarContract.Events.EVENT_LOCATION, "Centro de Simulación SENA")
            startActivity(intent)
        }
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_superior, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        when (item.itemId) {
            R.id.inicio -> startActivity(Intent(this, HomeActivity::class.java))
            R.id.acerca -> startActivity(Intent(this, AcercaActivity::class.java))
            R.id.servicios -> startActivity(Intent(this, ServiciosActivity::class.java))
            R.id.simulaciones -> startActivity(Intent(this, SimulacionesActivity::class.java))
            R.id.contacto -> startActivity(Intent(this, ContactoActivity::class.java))
        }
        return true
    }
}