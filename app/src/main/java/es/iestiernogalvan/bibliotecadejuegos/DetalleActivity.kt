package es.iestiernogalvan.bibliotecadejuegos

import android.nfc.NfcAdapter.EXTRA_ID
import android.provider.Settings.Global.getString
import es.iestiernogalvan.bibliotecadejuegos.databinding.ActivityDetalleBinding
import es.iestiernogalvan.bibliotecadejuegos.misjuegos.BibliotecaJuegos

class DetalleActivity {
    private lateinit var binding: ActivityDetalleBinding

    fun abrirDetalle(){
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