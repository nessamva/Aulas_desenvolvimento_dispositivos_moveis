package br.unisanta.filmesfavoritos.model

import br.unisanta.filmesfavoritos.model.Filme

class FilmeDaoImpl : FilmeDao {
    companion object {
        private val filmes = mutableListOf<Filme>()
    }

    override fun adicionarFilme(filme: Filme) {
        filmes.add(filme)
    }

    override fun obterFilmes(): List<Filme> = filmes
}