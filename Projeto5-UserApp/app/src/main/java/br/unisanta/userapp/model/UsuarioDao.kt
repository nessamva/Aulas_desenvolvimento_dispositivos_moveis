package br.unisanta.userapp.model

interface UsuarioDao {
    fun cadastrar(usuario: Usuario): Boolean
    fun autenticar(email: String, senha: String): Boolean
    fun listarUsuarios(): List<Usuario>
}