package br.unisanta.minhastarefas.model

import br.unisanta.minhastarefas.model.Tarefa

class TarefaDaoImpl : TarefaDao {

    companion object {
        private val tarefas = mutableListOf<Tarefa>()
    }

    override fun adicionarTarefa(tarefa: Tarefa) {
        tarefas.add(tarefa)
    }

    override fun obterTarefas(): List<Tarefa> {
        return tarefas
    }
}