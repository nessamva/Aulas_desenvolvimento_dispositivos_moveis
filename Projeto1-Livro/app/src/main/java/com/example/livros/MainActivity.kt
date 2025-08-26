package com.example.livros


import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtTitulos = findViewById<EditText>(R.id.edtTitulos)
        val edtAutores = findViewById<EditText>(R.id.edtAutores)
        val btnCadastrar = findViewById<Button>(R.id.btnCadastrar)
        val fabMostra = findViewById<FloatingActionButton>(R.id.fabMostra)
        var cad = Livro ("","")

        btnCadastrar.setOnClickListener {
            val titulo = edtTitulos.text.toString().trim()
            val autor = edtAutores.text.toString().trim()

            cad = Livro(titulo,autor)

            if (titulo.isEmpty() || autor.isEmpty()) {
                if (titulo.isEmpty()) edtTitulos.error = "Informe o título"
                if (autor.isEmpty()) edtAutores.error = "Informe o autor"
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Sucesso")
            builder.setMessage("Cadastro OK!")
            val dialog = builder.create()
            dialog.show()
            //edtTitulos.text.clear()
            //edtAutores .text.clear()

        }

        fabMostra.setOnClickListener {

            val titulo = edtTitulos.text.toString().trim()
            val autor = edtAutores.text.toString().trim()

           val intent = Intent(this, DetalhesActivity::class.java).apply {
                putExtra("EXTRA_TITULO", titulo)
                putExtra("EXTRA_AUTOR", autor)
            }
            startActivity(intent)
        }

    }
}
