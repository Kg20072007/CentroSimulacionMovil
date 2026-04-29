package com.example.centrosimulacionsena

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar

class HomeActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        findViewById<Button>(R.id.btnServicios).setOnClickListener {
            startActivity(Intent(this, ServiciosActivity::class.java))
        }

        findViewById<Button>(R.id.btnInventario).setOnClickListener {
            startActivity(Intent(this, InventarioActivity::class.java))
        }

        findViewById<Button>(R.id.btnEquipos).setOnClickListener {
            startActivity(Intent(this, EquiposActivity::class.java))
        }

        findViewById<Button>(R.id.btnCronograma).setOnClickListener {
            startActivity(Intent(this, CronogramaActivity::class.java))
        }

        findViewById<Button>(R.id.btnSimulaciones).setOnClickListener {
            startActivity(Intent(this, SimulacionesActivity::class.java))
        }

        findViewById<Button>(R.id.btnContacto).setOnClickListener {
            startActivity(Intent(this, ContactoActivity::class.java))
        }
    }
}