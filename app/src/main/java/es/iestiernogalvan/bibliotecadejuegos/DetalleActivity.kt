
package es.iestiernogalvan.bibliotecadejuegos

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import es.iestiernogalvan.bibliotecadejuegos.databinding.ActivityDetalleBinding
import es.iestiernogalvan.bibliotecadejuegos.misjuegos.BibliotecaJuegos
import es.iestiernogalvan.bibliotecadejuegos.misjuegos.Juego

class DetalleActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetalleBinding

    companion object {
        const val EXTRA_JUEGO_ID = "extra_juego_id"
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val id = intent.getIntExtra(EXTRA_JUEGO_ID, -1)
        val juego = BibliotecaJuegos.buscar(id)

        if (juego == null) {
            finish()
            return
        }

        mostrarJuego(juego)

        binding.botonBorrar.setOnClickListener {
            confirmarBorrado(juego)
        }
    }

    private fun mostrarJuego(juego: Juego) {

        binding.textoTitulo.text = juego.titulo
        binding.textoDesarrolladora.text = juego.desarrolladora

        binding.textoGenero.text =
            getString(R.string.detalle_genero, juego.genero)

        binding.textoFormato.text =
            getString(R.string.detalle_formato, juego.formato)

        binding.textoJugado.text =
            if (juego.jugado) {
                getString(R.string.detalle_jugado)
            } else {
                getString(R.string.detalle_no_jugado)
            }
    }

    private fun confirmarBorrado(juego: Juego) {

        AlertDialog.Builder(this)
            .setTitle(R.string.confirmar_borrado_titulo)
            .setMessage(R.string.confirmar_borrado_mensaje)
            .setPositiveButton(R.string.boton_borrar) { _, _ ->

                BibliotecaJuegos.borrar(juego.id)

                Toast.makeText(
                    this,
                    R.string.juego_borrado,
                    Toast.LENGTH_SHORT
                ).show()

                finish()
            }
            .setNegativeButton(R.string.boton_cancelar, null)
            .show()
    }
}
