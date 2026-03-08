
sealed class Result {
    data class Sucesso(val dados: String) : Result()
    data class Error(val mensagem: String) : Result()
    object Loading : Result()
}

fun processarResultado(resultado: Result) {
    when (resultado) {
        is Result.Sucesso -> println("Sucesso: ${resultado.dados}")
        is Result.Error -> println("Erro encontrado: ${resultado.mensagem}")
        is Result.Loading -> println("Carregando...")
    }
}

fun main() {
    processarResultado(Result.Loading)
    processarResultado(Result.Sucesso("Dados recebidos com sucesso!"))
    processarResultado(Result.Error("Falha na conexão"))
}