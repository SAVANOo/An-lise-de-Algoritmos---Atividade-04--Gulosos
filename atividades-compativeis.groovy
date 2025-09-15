/*
2. Atividades compatíveisDado um conjunto de atividades, cada uma com um horário de início e de término, selecione o máximo número de atividades que podem ser realizadas sem sobreposição de tempo.
Entrada: Lista de atividades com nome, horário de início e de término
Saída: O número máximo de atividades que podem ser selecionadas sem que nenhuma delas tenha sobreposição.
*/

class Atividade {
    String nome
    Integer inicio
    Integer fim

    public Atividade(String nome, Integer inicio, Integer fim) {
        this.nome = nome
        this.inicio = inicio
        this.fim = fim
    }
}

public List<Atividade> atividadesCompativeis(List<Atividade> atividades) {
    atividades = atividades.sort { it.fim }

    List<Atividade> selecionadas = []
    Integer ultimoFim = -1

    atividades.each { atividade ->
        if (atividade.inicio >= ultimoFim) {
            selecionadas << atividade
            ultimoFim = atividade.fim
        }
    }

    return selecionadas
}

List<Atividade> atividades = [
    new Atividade("A1", 1,4),
    new Atividade("A2", 3,5),
    new Atividade("A3", 0,6),
    new Atividade("A4", 5,7),
    new Atividade("A5", 8,9),
    new Atividade("A6", 5,9)
]

List<Atividade> selecionadas = atividadesCompativeis(atividades)
println("Máximo de atividades compatíveis: ${selecionadas.size()}")
println("Selecionadas: ${selecionadas*.nome}")
