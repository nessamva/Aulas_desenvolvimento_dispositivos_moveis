package br.unisanta.userapp.view

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.userapp.R
import br.unisanta.userapp.adapter.UsuarioAdapter
import br.unisanta.userapp.model.UsuarioDaoImpl
import com.google.android.material.floatingactionbutton.FloatingActionButton

class UsuariosActivity : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_usuarios)

        recyclerView = findViewById(R.id.recyclerViewUsuarios)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = UsuarioAdapter(UsuarioDaoImpl.listarUsuarios())
        val fabVoltar: FloatingActionButton = findViewById(R.id.fabVoltar)

        fabVoltar.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }

    }

}