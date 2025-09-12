package br.unisanta.userapp.view

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import br.unisanta.userapp.R
import br.unisanta.userapp.model.Usuario
import br.unisanta.userapp.model.UsuarioDaoImpl
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    private lateinit var edtEmail: TextInputEditText
    private lateinit var edtSenha: TextInputEditText
    private lateinit var btnLogar: MaterialButton
    private lateinit var btnCadastrar: MaterialButton
    private lateinit var tvEsqueceuSenha: TextView

    private var modoCadastro = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        edtEmail = findViewById(R.id.edtEmail)
        edtSenha = findViewById(R.id.edtSenha)
        btnLogar = findViewById(R.id.btnLogar)
        btnCadastrar = findViewById(R.id.btnCadastrar)
        tvEsqueceuSenha = findViewById(R.id.tvEsqueceuSenha)


        btnLogar.setOnClickListener {
            val email = edtEmail.text.toString()
            val senha = edtSenha.text.toString()

            if (email.isEmpty() || senha.isEmpty()) {
                Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (UsuarioDaoImpl.autenticar(email, senha)) {
                Toast.makeText(this, "Login realizado com sucesso!", Toast.LENGTH_SHORT).show()

                // Abre a tela de usuários
                val intent = Intent(this, UsuariosActivity::class.java)
                startActivity(intent)
            } else {
                Toast.makeText(this, "E-mail ou senha inválidos", Toast.LENGTH_SHORT).show()
            }
        }


        btnCadastrar.setOnClickListener {
            if (!modoCadastro) {
                modoCadastro = true
                btnLogar.visibility = View.GONE
                tvEsqueceuSenha.visibility = View.GONE
                btnCadastrar.text = "Confirmar Cadastro"
            } else {
                val email = edtEmail.text.toString()
                val senha = edtSenha.text.toString()

                if (email.isEmpty() || senha.isEmpty()) {
                    Toast.makeText(this, "Preencha todos os campos", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                val usuario = Usuario(email, senha)
                val sucesso = UsuarioDaoImpl.cadastrar(usuario)

                if (sucesso) {
                    Toast.makeText(this, "Cadastro realizado com sucesso!", Toast.LENGTH_SHORT).show()
                    modoCadastro = false
                    btnLogar.visibility = View.VISIBLE
                    tvEsqueceuSenha.visibility = View.VISIBLE
                    btnCadastrar.text = "Cadastrar"
                    edtEmail.text?.clear()
                    edtSenha.text?.clear()
                } else {
                    Toast.makeText(this, "Usuário já cadastrado", Toast.LENGTH_SHORT).show()
                }
            }
        }


        tvEsqueceuSenha.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle("Esqueceu a senha")
                .setMessage("Fale com o Administrador")
                .setPositiveButton("OK", null)
                .show()
        }
    }
}