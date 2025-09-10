package com.example.fichasuperheroi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val editCodinome = findViewById<EditText>(R.id.codinome)
        val bntCriarPerfil = findViewById<Button>(R.id.CriadorPerfil)

        bntCriarPerfil.setOnClickListener {
            val codinome = editCodinome.text.toString().trim()

            if(codinome.isEmpty()) {
                Toast.makeText(this, "Digite um codinome!", Toast.LENGTH_SHORT).show()
            }else{
                val intent = Intent(this, CriacaoHeroi::class.java)
                intent.putExtra("codinome", codinome)
                startActivity(intent)
            }

        }

    }
}