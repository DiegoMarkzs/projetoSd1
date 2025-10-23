


fun main(){
    println("Questao 1: "+questao1())
    println("\nQuestao 2: "+questao2())
    println("\nQuestao 3: "+questao3())
    println("\nQuestao 4: "+questao4())
    println("\nQuestao 5: "+questao5())
    println("\nQuestao 6: "+questao6(5))
    println("\nQuestao 7: "+questao7(3, 5))
    println("\nQuestao 8: "+questao8(2, 8))
    println("\nQuestao 9: "+questao9())
    println("\nQuestao 10: "+questao10())
    println("\nQuestao 11: "+questao11())
    println("\nQuestao 12: "+questao12())
}

fun questao1() {

    val numerosUltimo: List<Int> = listOf(1,1,2,3,5,8)

    println(numerosUltimo.last())
}


fun questao2() {

    val numerosPenultimo: List<Int> = listOf(1,1,2,3,5,8)
    println(numerosPenultimo[numerosPenultimo.size - 2])
}

fun questao3(){

    val numerosPalindromo: List<Int> = listOf(1,2,3,2,1)
    println(numerosPalindromo.reversed())
}

fun questao4() {
    val lista = "aaaabccaadeeee".toList()
    var contador = 1
    var palavraAtual = lista[0]

    for (i in 1 until lista.size) {
        if (lista[i] == palavraAtual) {
            contador++
        } else {
            println("($contador, $palavraAtual)")
            palavraAtual = lista[i]
            contador = 1
        }
    }

    println("($contador, $palavraAtual)")
}

fun questao5(){

    val lista = "aaaabccaadeeee".toList()
    var contador = 1
    var palavraAtual = lista[0]

    var listaComplementar: MutableList<String> = mutableListOf()
    var listaMutavel: MutableList<String> = mutableListOf()

    for (i in 1 until lista.size) {
        if (lista[i] == palavraAtual) {
            contador++
        } else {

            listaComplementar.add(palavraAtual.toString())
            listaComplementar.add(contador.toString())
            listaMutavel.add(listaComplementar.toString())

            palavraAtual = lista[i]
            contador = 1
        }
        listaComplementar.clear()
    }

    listaComplementar.add(palavraAtual.toString())
    listaComplementar.add(contador.toString())
    listaMutavel.add(listaComplementar.toString())

    var palavra = ""

    for (i in 0 until listaMutavel.size){
        var numero = listaMutavel[i][4].toString().toInt()
        while(numero > 0){
            palavra += listaMutavel[i][1]
            numero -= 1
        }

    }
    println(palavra.toList())


}

fun questao6(numero: Int): Boolean {

    var divisoresCount = 1

    for(i in 1 until numero){
        if(numero % i == 0){
            divisoresCount++
            if(divisoresCount > 2){
                return false
            }
        }
    }

    return true

}

fun questao7(a: Int, b: Int): Int {
    var num1 = a
    var num2 = b

    while (num2 != 0) {
        val temp = num2
        num2 = num1 % num2
        num1 = temp
    }
    return num1
}


fun questao8(intervaloInicio: Int, intervaloFinal: Int): Boolean {

    var intervaloInicio = 7
    var intervaloFinal = 31

    for(i in intervaloInicio .. intervaloFinal){
        var ehPrimo = true

        for(j in 2 until i){
            if(i % j == 0){
                ehPrimo = false
                break;
            }
        }

        if (ehPrimo){
            print(i)
            print(", ")
        }
    }
    return true;
}

fun questao9(){
    val raiz = Node(2)
    raiz.insert(3)
    raiz.insert(5)
    raiz.insert(6)
    raiz.insert(1)

    println("Árvore em ordem:")
    raiz.printInOrder()
}

fun questao10(){
    val raiz = Node(2)
    raiz.insert(3)
    raiz.insert(5)
    raiz.insert(6)
    raiz.insert(1)

    println("Quantidade de folhas: ${raiz.leafCount()}")
}

fun questao11(){
    val raiz = Node(10)
    raiz.insert(3)
    raiz.insert(5)
    raiz.insert(6)
    raiz.insert(1)


    println("Valores das folhas: ${raiz.leafValues()}")
}

fun questao12(){
    val raiz = Node(2)
    raiz.insert(3)
    raiz.insert(5)
    raiz.insert(6)
    raiz.insert(1)


    println("Conversão toString: ${raiz.convertToString()}")
}







