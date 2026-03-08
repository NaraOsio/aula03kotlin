import kotlin.random.Random

class CharGenerator(val min: Char, val max: Char) {

    fun gerarCaracter(): Char {
        return (min.code..max.code).random().toChar()
    }
}

fun main() {
    val gerador = CharGenerator('A', 'Z')
    
    println("Gerando 5 caracteres aleatórios:")
    repeat(5) {
        println(gerador.gerarCaracter())
    }
}