package com.example.fichasuperheroi

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.ImageView
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class CriacaoHeroi : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_criacao_heroi)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val btnGerarFicha = findViewById<Button>(R.id.bntGerarFicha)

        btnGerarFicha.setOnClickListener {
            val codinome = intent.getStringExtra("codinome") ?: "Desconhecido"

            val alinhamento = when (findViewById<RadioGroup>(R.id.Lista).checkedRadioButtonId) {
                R.id.rbHeroi -> "Herói"
                R.id.rbVilao -> "Vilão"
                R.id.rbAntiHeroi -> "Anti-Herói"
                else -> "Desconhecido"
            }

            val poderesSelecionados = mutableListOf<String>()
            if (findViewById<CheckBox>(R.id.cbVoo).isChecked) poderesSelecionados.add("Voo")
            if (findViewById<CheckBox>(R.id.cbSuperForca).isChecked) poderesSelecionados.add("Super Força")
            if (findViewById<CheckBox>(R.id.cbTelepatia).isChecked) poderesSelecionados.add("Telepatia")
            if (findViewById<CheckBox>(R.id.cbRajadasEnergia).isChecked) poderesSelecionados.add("Rajadas de Energia")
            if (findViewById<CheckBox>(R.id.cbSuperVelocidade).isChecked) poderesSelecionados.add("Super Velocidade")

            val intent = Intent(this, FichaHeroi::class.java)
            intent.putExtra("codinome", codinome)
            intent.putExtra("alinhamento", alinhamento)
            intent.putExtra("poderes", poderesSelecionados.joinToString(", "))
            startActivity(intent)
        }
    }
}