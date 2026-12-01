package es.iestiernogalvan.bibliotecadejuegos

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import es.iestiernogalvan.bibliotecadejuegos.databinding.ActivityMainBinding
import es.iestiernogalvan.bibliotecadejuegos.misjuegos.BibliotecaJuegos

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adaptador: JuegoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.botonAnadir.setOnClickListener {
            startActivity(Intent(this, FormularioActivity::class.java))
        }

        adaptador = JuegoAdapter(BibliotecaJuegos.juegos) { juego -> abrirDetalle(juego) }
        binding.listaJuegos.layoutManager = LinearLayoutManager(this)
        binding.listaJuegos.adapter = adaptador


    }

    override fun onResume() {
        super.onResume()
        actualizarLista()
    }
    private fun actualizarLista() {
        adaptador.notifyDataSetChanged()
        binding.textoVacio.visibility = if (BibliotecaJuegos.juegos.isEmpty()) View.VISIBLE else View.GONE
    }


}