package com.example.cadastro_alunos


import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import kotlin.random.Random

class MatriculaActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_matricula)

        val edtnomeAlunoExibicao = findViewById<TextView>(R.id.edtnomeAlunoExibicao)
        val edtnomeMatricula = findViewById<TextView>(R.id.edtnomeMatricula)
        val btnGerarMatricula = findViewById<Button>(R.id.btnGerarMatricula)

        val nome = intent.getStringExtra("nomeAluno")
        edtnomeAlunoExibicao.text = "Nome: $nome"

        btnGerarMatricula.setOnClickListener {
            val matricula = Random.nextInt(1000, 99999)
            edtnomeMatricula.text = "Matrícula: $matricula"
        }
    }
}
