/*
1. Troco mínimoDado um valor de troco e um conjunto de denominações de moedas, determine o menor número de moedas necessárias para fornecer o troco.
Entrada: Valor inteiro V e um conjunto de denominações de moedas {1,5,10,25,50,100}
Saída: O número mínimo de moedas
*/

public Integer trocoMinimo(Integer valor, List<Integer> moedas) {
    moedas = moedas.sort().reverse()
    Integer contador = 0
    Integer restante = valor

    moedas.each { moeda ->
        while (restante >= moeda) {
            restante -= moeda
            contador++
        }
    }

    return contador
}

List<Integer> moedas = [1, 5, 10, 25, 50, 100]
println("Troco mínimo para 289: ${trocoMinimo(289, moedas)} moedas")