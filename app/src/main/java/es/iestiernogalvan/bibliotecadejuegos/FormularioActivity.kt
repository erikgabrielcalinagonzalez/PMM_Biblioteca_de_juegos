
package es.iestiernogalvan.bibliotecadejuegos

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import es.iestiernogalvan.bibliotecadejuegos.databinding.ActivityFormularioBinding
import es.iestiernogalvan.bibliotecadejuegos.misjuegos.BibliotecaJuegos

class FormularioActivity : AppCompatActivity() {

    private lateinit var binding: ActivityFormularioBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        binding = ActivityFormularioBinding.inflate(layoutInflater)
        setContentView(binding.root)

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

        binding.botonGuardar.setOnClickListener {
            guardar()
        }

        binding.botonCancelar.setOnClickListener {
            finish()
        }
    }

    private fun guardar() {

        val titulo = binding.editTitulo.text.toString().trim()
        val desarrolladora = binding.editDesarolladora.text.toString().trim()

        if (titulo.isEmpty()) {
            binding.editTitulo.error = getString(R.string.error_obligatorio)
            binding.editTitulo.requestFocus()
            return
        }

        if (desarrolladora.isEmpty()) {
            binding.editDesarolladora.error = getString(R.string.error_obligatorio)
            binding.editDesarolladora.requestFocus()
            return
        }

        val genero = binding.spinnerGenero.selectedItem.toString()

        val formato = when (binding.grupoFormato.checkedRadioButtonId) {
            R.id.radio_fisico -> getString(R.string.formato_op1)
            R.id.radio_digital -> getString(R.string.formato_op2)
            R.id.radio_realidad_virtual -> getString(R.string.formato_op3)
            else -> getString(R.string.formato_op1)
        }

        val jugado = binding.checkJugado.isChecked

        BibliotecaJuegos.anadir(
            titulo,
            desarrolladora,
            genero,
            formato,
            jugado
        )

        Log.d("BibliotecaJuegos", "Juego guardado: $titulo")

        Toast.makeText(
            this,
            R.string.juego_guardado,
            Toast.LENGTH_SHORT
        ).show()

        finish()
    }
}
