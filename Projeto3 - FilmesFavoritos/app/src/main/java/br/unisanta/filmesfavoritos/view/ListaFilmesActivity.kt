package br.unisanta.filmesfavoritos.view

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.filmesfavoritos.R
import br.unisanta.filmesfavoritos.adapter.FilmeAdapter
import br.unisanta.filmesfavoritos.model.FilmeDaoImpl
import com.google.android.material.floatingactionbutton.FloatingActionButton

class ListaFilmesActivity : AppCompatActivity(){

    private val filmeDao = FilmeDaoImpl()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista_filmes)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView_filmes)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = FilmeAdapter(filmeDao.obterFilmes())


        val fabVoltar = findViewById<FloatingActionButton>(R.id.fab_voltar)
        fabVoltar.setOnClickListener {
            finish()
        }
    }
}