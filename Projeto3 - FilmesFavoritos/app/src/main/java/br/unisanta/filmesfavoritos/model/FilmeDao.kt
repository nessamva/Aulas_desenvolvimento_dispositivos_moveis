package br.unisanta.filmesfavoritos.model

import br.unisanta.filmesfavoritos.model.Filme

interface FilmeDao {
    fun adicionarFilme(filme: Filme)
    fun obterFilmes(): List<Filme>
}