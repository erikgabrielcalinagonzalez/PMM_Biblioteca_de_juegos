package es.iestiernogalvan.bibliotecadejuegos

import android.nfc.NfcAdapter.EXTRA_ID
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import es.iestiernogalvan.bibliotecadejuegos.databinding.ActivityDetalleBinding
import es.iestiernogalvan.bibliotecadejuegos.databinding.ActivityFormularioBinding
import es.iestiernogalvan.bibliotecadejuegos.misjuegos.BibliotecaJuegos

class DetalleActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetalleBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityDetalleBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val id = intent.getIntExtra(EXTRA_ID, -1)
        val juego = BibliotecaJuegos.buscar(id)
        if (juego == null) {
            finish()
            return
        }
        binding.textoTitulo.text = juego.titulo
        binding.textoDesarrolladora.text = juego.desarrolladora
        binding.textoGenero.text = getString(R.string.detalle_genero, juego.genero)
        binding.textoFormato.text = getString(R.string.formato_juego, juego.formato)
        binding.textoJugado.text = getString(if (juego.jugado) R.string.form_chek_jugado else R.string.no_jugado)
        binding.botonBorrar.setOnClickListener { confirmarBorrado(juego) }
    }

}