package br.unisanta.minhastarefas.adapter

import android.graphics.Paint
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.minhastarefas.R
import br.unisanta.minhastarefas.model.Tarefa
class TarefaAdapter(
    private val tarefas: List<Tarefa>,
    private val onConcluirClick: (Int) -> Unit
) : RecyclerView.Adapter<TarefaAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNome: TextView = itemView.findViewById(R.id.tv_nome)
        val tvDescricao: TextView = itemView.findViewById(R.id.tv_descricao)
        val btnConcluir: Button = itemView.findViewById(R.id.btn_concluir)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_tarefa, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val tarefa = tarefas[position]
        holder.tvNome.text = tarefa.nome
        holder.tvDescricao.text = tarefa.descricao

        if (tarefa.concluida) {
            holder.tvNome.paintFlags = holder.tvNome.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.tvDescricao.paintFlags = holder.tvDescricao.paintFlags or Paint.STRIKE_THRU_TEXT_FLAG
            holder.btnConcluir.isEnabled = false
            holder.btnConcluir.text = "Concluída"
        } else {
            holder.tvNome.paintFlags = holder.tvNome.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.tvDescricao.paintFlags = holder.tvDescricao.paintFlags and Paint.STRIKE_THRU_TEXT_FLAG.inv()
            holder.btnConcluir.isEnabled = true
            holder.btnConcluir.text = "Concluir"
        }

        holder.btnConcluir.setOnClickListener {
            onConcluirClick(position)
        }
    }

    override fun getItemCount(): Int = tarefas.size
}