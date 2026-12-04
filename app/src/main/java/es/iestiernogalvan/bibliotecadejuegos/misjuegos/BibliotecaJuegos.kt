
package es.iestiernogalvan.bibliotecadejuegos.misjuegos

object BibliotecaJuegos {

    val juegos = mutableListOf(
        Juego(1, "Minecraft", "Mojang", "Aventura", "Digital", true),
        Juego(2, "The Legend of Zelda: Breath of the Wild", "Nintendo", "Aventura", "Físico", true),
        Juego(3, "Resident Evil 4", "Capcom", "Terror", "Digital", false)
    )

    private var ultimoId = 3

    fun anadir(
        titulo: String,
        desarrolladora: String,
        genero: String,
        formato: String,
        jugado: Boolean
    ) {
        ultimoId++

        juegos.add(
            Juego(ultimoId, titulo, desarrolladora, genero, formato, jugado)
        )
    }

    fun buscar(id: Int): Juego? {
        return juegos.find { it.id == id }
    }

    fun borrar(id: Int) {
        juegos.removeAll { it.id == id }
    }

    fun borrarTodos() {
        juegos.clear()
    }
}
