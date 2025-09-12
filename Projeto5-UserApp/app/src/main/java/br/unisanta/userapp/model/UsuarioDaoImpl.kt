package br.unisanta.userapp.model

object UsuarioDaoImpl: UsuarioDao {
    private val usuarios = mutableListOf<Usuario>()

    override fun cadastrar(usuario: Usuario): Boolean {
        if (usuarios.any { it.email == usuario.email }) return false
        usuarios.add(usuario)
        return true
    }

    override fun autenticar(email: String, senha: String): Boolean {
        return usuarios.any { it.email == email && it.senha == senha }
    }

    override fun listarUsuarios(): List<Usuario> {
        return usuarios
    }
}