fun main() {
    print("Digite a Base Maior: ")
    val baseMaior = readLine()!!.toDouble()

    print("Digite a Base Menor: ")
    val baseMenor = readLine()!!.toDouble()

    print("Digite a Altura: ")
    val altura = readLine()!!.toDouble()

    val area = (baseMaior + baseMenor) * altura /2
    print("A area do seu Trapézio é: $area: ")
}