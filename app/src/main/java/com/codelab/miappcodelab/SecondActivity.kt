package com.codelab.miappcodelab

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.codelab.miappcodelab.databinding.ActivitySecondBinding

class SecondActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecondBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecondBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val nombre = intent.getStringExtra("NOMBRE") ?: "Invitado"
        val edad = intent.getIntExtra("EDAD", 0)

        binding.tvBienvenida.text = "¡Hola, $nombre! Tienes $edad años."

        binding.btnRegresar.setOnClickListener {
            finish()
        }
    }
}