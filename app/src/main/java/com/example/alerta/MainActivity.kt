package com.example.alerta


import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Encontrar los elementos en pantalla
        val editText = findViewById<EditText>(R.id.editTextText)
        val button = findViewById<Button>(R.id.button)
        val textView = findViewById<TextView>(R.id.textView)

        // Configurar el botón
        button.setOnClickListener {
            val problema = editText.text.toString()

            if (problema.isNotEmpty()) {
                textView.text = "🔰 Reporte Enviado:\n$problema"
                Toast.makeText(this, "¡Alerta registrada!", Toast.LENGTH_SHORT).show()
                editText.text.clear()
            } else {
                Toast.makeText(this, "Escribe una alerta primero", Toast.LENGTH_SHORT).show()
            }
        }
    }
}