fun mostrarMenu() {
    println("Consulta el estado de tu pedido:")
    println("1. En preparación")
    println("2. Enviado")
    println("0. Salir")
}

fun main() {
    var opcion: Int?

    do {
        mostrarMenu()
        opcion = readlnOrNull()?.toIntOrNull()

        while (opcion !in 0..2) {
            println("Por favor, selecciona una opción válida:")
            opcion = readlnOrNull()?.toIntOrNull()
        }

        when (opcion) {
            1 -> println("Tu pedido está en preparación.")
            2 -> println("Tu pedido ha sido enviado.")
            0 -> println("Saliendo del programa.")
        }

    } while (opcion != 0)
}

