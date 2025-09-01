package br.unisanta.filmesfavoritos.view

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.unisanta.filmesfavoritos.R
import br.unisanta.filmesfavoritos.model.Filme
import br.unisanta.filmesfavoritos.model.FilmeDaoImpl

class MainActivity : AppCompatActivity() {

    private val filmeDao = FilmeDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtTitulo = findViewById<EditText>(R.id.edt_titulo)
        val edtDiretor = findViewById<EditText>(R.id.edt_diretor)
        val btnAdicionar = findViewById<Button>(R.id.btn_adicionar)
        val btnListar = findViewById<Button>(R.id.btn_listar_filmes)

        btnAdicionar.setOnClickListener {
            val titulo = edtTitulo.text.toString().trim()
            val diretor = edtDiretor.text.toString().trim()
            if (titulo.isNotEmpty() && diretor.isNotEmpty()) {
                filmeDao.adicionarFilme(Filme(titulo, diretor))
                edtTitulo.text.clear()
                edtDiretor.text.clear()
            }
        }

        btnListar.setOnClickListener {
            val intent = Intent(this, ListaFilmesActivity::class.java)
            startActivity(intent)
        }
    }
}

private fun Button.setOnClickListener(function: () -> Unit) {}
