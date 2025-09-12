package br.unisanta.app_list.models

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import br.unisanta.app_list.R

class FilmeAdapter(private val filmes: MutableList<Filme>) :
    RecyclerView.Adapter<FilmeAdapter.FilmeViewHolder>() {

    class FilmeViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val titulo: TextView = itemView.findViewById(R.id.txtTitulo)
        val genero: TextView = itemView.findViewById(R.id.txtGenero)
        val avaliacao: TextView = itemView.findViewById(R.id.txtAvaliacao)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FilmeViewHolder {
        val view = LayoutInflater.from(parent.context).inflate(R.layout.item_filme, parent, false)
        return FilmeViewHolder(view)
    }

    override fun onBindViewHolder(holder: FilmeViewHolder, position: Int) {
        val filme = filmes[position]
        holder.titulo.text = "🎬 ${filme.titulo}"
        holder.genero.text = "Gênero: ${filme.genero}"
        holder.avaliacao.text = "Avaliação: ${filme.avaliacao}/10"
    }

    override fun getItemCount(): Int = filmes.size

    fun addFilme(filme: Filme) {
        filmes.add(filme)
        notifyItemInserted(filmes.size - 1)
    }
}