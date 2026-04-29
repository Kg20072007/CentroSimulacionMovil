package com.example.centrosimulacionsena

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.content.FileProvider
import java.io.File

class InventarioActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_inventario)

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        val btnExcel = findViewById<Button>(R.id.btnExcel)

        btnExcel.setOnClickListener {

            val file = File(getExternalFilesDir(null), "inventario_sena.xlsx")
            file.writeText("Insumo,Cantidad\nGuantes,50\nGasas,100\nJeringas,80")

            val uri: Uri = FileProvider.getUriForFile(
                this,
                "${packageName}.provider",
                file
            )

            val intent = Intent(Intent.ACTION_VIEW)
            intent.setDataAndType(
                uri,
                "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet"
            )
            intent.flags = Intent.FLAG_GRANT_READ_URI_PERMISSION

            startActivity(Intent.createChooser(intent, "Abrir inventario con:"))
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