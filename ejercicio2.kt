fun main(){
    val temperaturas = listOf(18.0, 21.5, 19.0, 24.0, 17.5)
    var suma = 0.0
    var maximo = temperaturas[0]
    var minimo = temperaturas[0]
    
    for (temperatura in temperaturas) {
        suma = suma + temperatura
        maximo = if (temperatura > maximo) temperatura else maximo
        minimo = if (temperatura < minimo) temperatura else minimo
    }
    val media = suma / temperaturas.size
    
    println("La temperatura acumulada es: %.2f".format(suma))
    println("La temperatura máxima es: %.2f".format(maximo))
    println("La temperatura mínima es: %.2f".format(minimo))
    println("La temperatura media es: %.2f".format(media))
       
}