package com.example.blocodenotas

import android.content.SharedPreferences
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.EditText

class MainActivity : AppCompatActivity() {

    private lateinit var prefs: SharedPreferences
    private val PREFS_NAME = "anotacoes_sp"

    private lateinit var editTextAnotacao: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        editTextAnotacao = findViewById(R.id.editTextAnotacao)

        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE)

        val textoSalvo = prefs.getString("anotacao_rapida", "")
        editTextAnotacao.setText(textoSalvo)
    }

    override fun onPause() {
        super.onPause()

        val textoAtual = editTextAnotacao.text.toString()

        prefs.edit().apply {
            putString("anotacao_rapida", textoAtual)
            apply()
        }
    }
}
