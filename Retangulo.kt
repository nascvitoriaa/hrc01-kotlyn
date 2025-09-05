fun main() {
    print("Digite a Altura do Retangulo: ")
    val altura = readLine()!!.toDouble()

    print("Digite a Largura do Retangulo: ")
    val largura = readLine()!!.toDouble()

    val area = altura * largura
    print("A area do seu Retangulo é: $area")
}