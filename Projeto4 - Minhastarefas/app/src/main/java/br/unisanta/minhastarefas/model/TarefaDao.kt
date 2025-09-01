package br.unisanta.minhastarefas.model

import br.unisanta.minhastarefas.model.Tarefa

interface TarefaDao {
    fun adicionarTarefa(tarefa: Tarefa)
    fun obterTarefas(): List<Tarefa>
}