package br.unisanta.minhastarefas.view

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.minhastarefas.R
import br.unisanta.minhastarefas.adapter.TarefaAdapter
import br.unisanta.minhastarefas.model.Tarefa
import br.unisanta.minhastarefas.model.TarefaDaoImpl

class MainActivity : AppCompatActivity() {
    private val tarefaDao = TarefaDaoImpl()
    private lateinit var recyclerView: RecyclerView

    private lateinit var adapter: TarefaAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val edtNome = findViewById<EditText>(R.id.edt_nome)
        val edtDescricao = findViewById<EditText>(R.id.edt_descricao)
        val btnAdicionar = findViewById<Button>(R.id.btn_adicionar)

        recyclerView = findViewById(R.id.recyclerView_tarefas)
        adapter = TarefaAdapter(tarefaDao.obterTarefas()) { position ->
            val tarefa = tarefaDao.obterTarefas()[position]
            tarefa.concluida = true
            adapter.notifyItemChanged(position)
        }
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        btnAdicionar.setOnClickListener {
            val nome = edtNome.text.toString().trim()
            val descricao = edtDescricao.text.toString().trim()
            if (nome.isNotEmpty() && descricao.isNotEmpty()) {
                val tarefa = Tarefa(nome, descricao)
                tarefaDao.adicionarTarefa(tarefa)
                adapter.notifyItemInserted(tarefaDao.obterTarefas().size - 1)
                edtNome.text.clear()
                edtDescricao.text.clear()
            }
        }
    }
}