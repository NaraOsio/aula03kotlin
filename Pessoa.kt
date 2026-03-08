class Pessoa(val nome: String, val idade: Int) {

    fun caminhar() {
        println("caminhando")
    }

    fun falar() {
        println("falando")
    }
}

fun main() {
    val pessoa1 = Pessoa("João", 25)
    
    println("Nome: ${pessoa1.nome}, Idade: ${pessoa1.idade}")
    pessoa1.caminhar()
    pessoa1.falar()
}