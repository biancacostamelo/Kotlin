fun main() {
    var idade: Int
    var nome: String

    println("Escreva seu nome: ")
    nome = readLine().toString()

    println("Escreva sua idade: ")
    idade = readLine()!!.toInt()

    println("Seu nome é $nome e sua idade é $idade")
}