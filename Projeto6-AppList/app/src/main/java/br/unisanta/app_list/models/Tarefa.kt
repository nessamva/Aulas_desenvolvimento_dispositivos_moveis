package br.unisanta.app_list.models

data class Tarefa(
    var nome: String,
    var descricao: String,
    var concluida: Boolean = false
)