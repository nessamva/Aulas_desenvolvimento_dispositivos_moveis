package br.unisanta.app_list

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.app_list.models.Filme
import br.unisanta.app_list.models.FilmeAdapter

class FilmeActivity : AppCompatActivity() {

    private lateinit var adapter: FilmeAdapter
    private lateinit var filmes: MutableList<Filme>

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_filme)

        filmes = mutableListOf()
        adapter = FilmeAdapter(filmes)

        val recyclerView = findViewById<RecyclerView>(R.id.recyclerFilmes)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        val edtTitulo = findViewById<EditText>(R.id.edtTituloFilme)
        val chkAcao = findViewById<CheckBox>(R.id.chkAcao)
        val chkDrama = findViewById<CheckBox>(R.id.chkDrama)
        val chkComedia = findViewById<CheckBox>(R.id.chkComedia)
        val seekAvaliacao = findViewById<SeekBar>(R.id.seekAvaliacao)
        val txtAvaliacao = findViewById<TextView>(R.id.txtValorAvaliacao)
        val btnAdicionar = findViewById<Button>(R.id.btnAdicionarFilme)

        seekAvaliacao.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                txtAvaliacao.text = "$progress/10"
            }

            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        btnAdicionar.setOnClickListener {
            val titulo = edtTitulo.text.toString()
            val avaliacao = seekAvaliacao.progress
            val generos = mutableListOf<String>()
            if (chkAcao.isChecked) generos.add("Ação")
            if (chkDrama.isChecked) generos.add("Drama")
            if (chkComedia.isChecked) generos.add("Comédia")

            if (titulo.isNotEmpty() && generos.isNotEmpty()) {
                val generoStr = generos.joinToString(", ")
                adapter.addFilme(Filme(titulo, generoStr, avaliacao))
                edtTitulo.text.clear()
                chkAcao.isChecked = false
                chkDrama.isChecked = false
                chkComedia.isChecked = false
                seekAvaliacao.progress = 0
            } else {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
            }
        }
    }
}