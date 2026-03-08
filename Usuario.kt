data class Usuario(
    val nome: String,
    val idade: Int,
    val profissao: String,
    val cpf: String
)

fun main() {
    val usuarioOriginal = Usuario("Ana", 28, "Desenvovedora", "999.888.777-66")
    
    val usuarioComNomeCompleto = usuarioOriginal.copy(nome = "Nara")
    
    println("Registro Original: $usuarioOriginal")
    println("Registro Atualizado: $usuarioComNomeCompleto")
}