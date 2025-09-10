package com.example.fichasuperheroi


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat


class FichaHeroi : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_ficha_heroi)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val codinome = intent.getStringExtra("codinome")
        val alinhamento = intent.getStringExtra("alinhamento")
        val poderes = intent.getStringExtra("poderes")

        val Codinome = findViewById<TextView>(R.id.Codinome)
        val Alinhamento = findViewById<TextView>(R.id.Alinhamento)
        val Poderes = findViewById<TextView>(R.id.Poderes)

        Codinome.text = "Codinome: $codinome"
        Alinhamento.text = "Alinhamento: $alinhamento"
        Poderes.text = "Poderes:\n$poderes"

    }
}

