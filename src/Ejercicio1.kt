fun main() {
    val numero = 3

    val dia = when (numero) {
        1 -> "Lunes"
        2 -> "Martes"
        3 -> "Miércoles"
        else -> "Día inválido"
    }

    println(dia)
}
