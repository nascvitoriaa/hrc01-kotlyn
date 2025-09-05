fun main() {
    print("Digite o lado 1: ")
    val lado1 = readLine()!!.toDouble()

    print("Digite o lado 2: ")
    val lado2 = readLine()!!.toDouble()

    val area = lado1 * lado2
    print("A area do seu Quadrado é: $area ²")
}