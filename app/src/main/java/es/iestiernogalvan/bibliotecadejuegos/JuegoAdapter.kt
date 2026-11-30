package es.iestiernogalvan.bibliotecadejuegos

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import es.iestiernogalvan.bibliotecadejuegos.databinding.ItemJuegoBinding
import es.iestiernogalvan.bibliotecadejuegos.misjuegos.BibliotecaJuegos.juegos
import es.iestiernogalvan.bibliotecadejuegos.misjuegos.Juego

class JuegoAdapter (
    private val libros: List<Juego>,
    private val alPulsar: (Juego) -> Unit
) : RecyclerView.Adapter<JuegoAdapter.JuegoViewHolder>() {
        // Guarda las vistas de una tarjeta para no buscarlas cada vez que se reutiliza
        class JuegoViewHolder(val binding: ItemJuegoBinding) : RecyclerView.ViewHolder(binding.root)

    // Crea una tarjeta nueva a partir de item_libro.xml
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): JuegoViewHolder {
        val binding = ItemJuegoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return JuegoViewHolder(binding)
    }
    override fun onBindViewHolder(holder: JuegoViewHolder, position: Int) {
        val juego = juegos[position]
        holder.binding.textoTitulo.text = juego.titulo
        holder.binding.textoDesarrolladora.text = juego.desarrolladora
        holder.binding.root.setOnClickListener { alPulsar(juego) }
    }

    override fun getItemCount() = libros.size
}