package br.unisanta.applist.models

data class Tarefa(
    var nome: String,
    var descricao: String,
    var concluida: Boolean = false
)