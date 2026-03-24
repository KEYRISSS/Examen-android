package com.example.appnombre

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class SegundaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_segunda)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        //Saludo
        val txtSaludo = findViewById<TextView>(R.id.txtSaludo)
        val nombre = intent.getStringExtra("NOMBRE")
        txtSaludo.text = "Hola $nombre"

        //Botones
        val btnRegresar = findViewById<Button>(R.id.btnRegresar)
        val btnWeb = findViewById<Button>(R.id.btnWeb)

        //Regresar a la pantalla anterior
        btnRegresar.setOnClickListener {
            finish()
        }

        //Abrir página de CUValles
        btnWeb.setOnClickListener {
            val intent = Intent(Intent.ACTION_VIEW)
            intent.data = Uri.parse("https://cuvalles.udg.mx/")
            startActivity(intent)
        }
    }
}