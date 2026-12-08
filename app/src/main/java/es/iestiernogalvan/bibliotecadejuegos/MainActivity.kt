
package es.iestiernogalvan.bibliotecadejuegos

import android.content.Intent
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import es.iestiernogalvan.bibliotecadejuegos.databinding.ActivityMainBinding
import es.iestiernogalvan.bibliotecadejuegos.misjuegos.BibliotecaJuegos
import es.iestiernogalvan.bibliotecadejuegos.misjuegos.Juego

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adaptador: JuegoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        adaptador = JuegoAdapter(BibliotecaJuegos.juegos) { juego ->
            abrirDetalle(juego)
        }

        binding.listaJuegos.layoutManager = LinearLayoutManager(this)
        binding.listaJuegos.adapter = adaptador

        binding.botonAnadir.setOnClickListener {
            startActivity(Intent(this, FormularioActivity::class.java))
        }
    }

    override fun onResume() {
        super.onResume()
        actualizarLista()
    }

    private fun actualizarLista() {
        adaptador.notifyDataSetChanged()

        binding.textoVacio.visibility =
            if (BibliotecaJuegos.juegos.isEmpty()) {
                View.VISIBLE
            } else {
                View.GONE
            }
    }

    private fun abrirDetalle(juego: Juego) {
        val intent = Intent(this, DetalleActivity::class.java)

        intent.putExtra(
            DetalleActivity.EXTRA_JUEGO_ID,
            juego.id
        )

        startActivity(intent)
    }

    override fun onCreateOptionsMenu(menu: Menu): Boolean {
        menuInflater.inflate(R.menu.menu_principal, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {

        return when (item.itemId) {

            R.id.opcion_borrar_todos -> {
                confirmarBorradoTodos()
                true
            }

            R.id.opcion_acerca_de -> {
                mostrarAcercaDe()
                true
            }

            else -> super.onOptionsItemSelected(item)
        }
    }

    private fun confirmarBorradoTodos() {

        AlertDialog.Builder(this)
            .setTitle(R.string.confirmar_borrado_titulo)
            .setMessage(R.string.confirmar_borrar_todos)
            .setPositiveButton(R.string.boton_borrar) { _, _ ->

                BibliotecaJuegos.borrarTodos()
                actualizarLista()

                Toast.makeText(
                    this,
                    R.string.juegos_borrados,
                    Toast.LENGTH_SHORT
                ).show()
            }
            .setNegativeButton(R.string.boton_cancelar, null)
            .show()
    }

    private fun mostrarAcercaDe() {

        AlertDialog.Builder(this)
            .setTitle(R.string.acerca_de_titulo)
            .setMessage(R.string.acerca_de_mensaje)
            .setPositiveButton(R.string.boton_aceptar, null)
            .show()
    }
}
