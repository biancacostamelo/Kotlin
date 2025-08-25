import kotlin.math.PI

fun main() {
    println("Digite um número correspondente à forma que deseja calcular: ")
    println("[1: Retângulo]")
    println("[2: Quadrado]")
    println("[3: Losango]")
    println("[4: Trapézio]")
    println("[5: Paralelogramo]")
    println("[6: Triângulo]")
    println("[7: Círculo]")

    val numero = readLine()!!.toInt()

    when (numero) {
        1 -> {
            // Retângulo
            print("Qual o valor da base?: ")
            val base = readLine()!!.toDouble()
            print("Qual o valor da altura?: ")
            val altura = readLine()!!.toDouble()
            val area = base * altura
            println("Área do retângulo: $area")
        }

        2 -> {
            // Quadrado
            print("Qual o valor do lado?: ")
            val lado = readLine()!!.toDouble()
            val area = lado * lado
            println("Área do quadrado: $area")
        }

        3 -> {
            // Losango
            print("Informe a diagonal maior: ")
            val dMaior = readLine()!!.toDouble()
            print("Informe a diagonal menor: ")
            val dMenor = readLine()!!.toDouble()
            val area = (dMaior * dMenor) / 2
            println("Área do losango: $area")
        }

        4 -> {
            // Trapézio
            print("Informe a base maior: ")
            val bMaior = readLine()!!.toDouble()
            print("Informe a base menor: ")
            val bMenor = readLine()!!.toDouble()
            print("Informe a altura: ")
            val altura = readLine()!!.toDouble()
            val area = ((bMaior + bMenor) * altura) / 2
            println("Área do trapézio: $area")
        }

        5 -> {
            // Paralelogramo
            print("Informe a base: ")
            val base = readLine()!!.toDouble()
            print("Informe a altura: ")
            val altura = readLine()!!.toDouble()
            val area = base * altura
            println("Área do paralelogramo: $area")
        }

        6 -> {
            // Triângulo
            print("Informe a base: ")
            val base = readLine()!!.toDouble()
            print("Informe a altura: ")
            val altura = readLine()!!.toDouble()
            val area = (base * altura) / 2
            println("Área do triângulo: $area")
        }

        7 -> {
            // Círculo
            print("Informe o valor do raio: ")
            val raio = readLine()!!.toDouble()
            val area = PI * raio * raio
            println("Área do círculo: $area m²")
        }

        else -> {
            println("Coloque um número válido")
        }
    }
}
