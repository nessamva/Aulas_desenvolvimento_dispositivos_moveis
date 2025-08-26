package com.example.livros

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class DetalhesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_detalhes)

        val edtTitulo = findViewById<TextView>(R.id.edtTitulo)
        val edtAutor  = findViewById<TextView>(R.id.edtAutor)
        val fabVolta = findViewById<FloatingActionButton>(R.id.fabVolta)

        val titulo = intent.getStringExtra("EXTRA_TITULO") ?: "—"
        val autor  = intent.getStringExtra("EXTRA_AUTOR") ?: "—"

        edtTitulo.text = "Título: $titulo"
        edtAutor.text  = "Autor: $autor"

        fabVolta.setOnClickListener {
            finish()
        }
    }
}