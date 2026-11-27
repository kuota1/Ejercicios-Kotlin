fun main() {
    println("Introduce el importe en euros:")
    var importe = readlnOrNull()?.toDoubleOrNull()

    while (importe == null || importe <= 0) {
        println("Importe inválido. Introduce un importe mayor a cero:")
        importe = readlnOrNull()?.toDoubleOrNull()
    }

    println("El importe es: $importe")

    println("Selecciona el método de pago:")
    println("1. Tarjeta")
    println("2. Transferencia")
    println("3. Efectivo")

    var metodo = readlnOrNull()?.toIntOrNull()

    while (metodo !in 1..3) {
        println("Método inválido. Selecciona 1, 2 o 3:")
        metodo = readlnOrNull()?.toIntOrNull()
    }

    val pago = when (metodo) {
        1 -> "Tarjeta"
        2 -> "Transferencia"
        3 -> "Efectivo"
        else -> "Método no válido"
    }

    println("Método de pago: $pago")

    val descuento = if (importe >= 100.0) 0.10 else 0.0
    val importefinal = importe * (1 - descuento)

    println("Total a pagar: %.2f euros".format(importefinal))
}
