fun main() {
    print("Informe o raio do Circulo: ")
    val raio = readLine()!!.toDouble()

    val pi = 3.14
    val area = pi * (raio * raio)

    print("O raio do seu Circulo é: $area: ")
}