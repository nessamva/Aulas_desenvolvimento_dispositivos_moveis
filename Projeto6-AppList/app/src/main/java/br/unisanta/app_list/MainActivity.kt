package br.unisanta.app_list

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        findViewById<Button>(R.id.btnFilmes).setOnClickListener {
            startActivity(Intent(this, FilmeActivity::class.java))
        }

        findViewById<Button>(R.id.btnTarefas).setOnClickListener {
            startActivity(Intent(this, TarefaActivity::class.java))
        }
    }
}