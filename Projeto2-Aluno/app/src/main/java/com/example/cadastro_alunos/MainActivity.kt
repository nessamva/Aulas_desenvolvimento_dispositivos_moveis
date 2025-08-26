package com.example.cadastro_alunos



import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton
import android.widget.EditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtnomeAluno = findViewById<EditText>(R.id.edtnomeAluno)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)

        fabAdd.setOnClickListener {
            val nome = edtnomeAluno.text.toString()
            val intent = Intent(this, MatriculaActivity::class.java)
            intent.putExtra("nomeAluno", nome)
            startActivity(intent)
        }
    }
}
