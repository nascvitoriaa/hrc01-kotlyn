fun main() {
    print("Informe a Base do seu Triangulo: ")
    val base = readLine()!!.toDouble()

    print("Informe a Altura do seu Triangulo: ")
    val altura = readLine()!!.toDouble()

    val area = base * altura /2
    print("A area do seu Triangulo é: $area: ")
}