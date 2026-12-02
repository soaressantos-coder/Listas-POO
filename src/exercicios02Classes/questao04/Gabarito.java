package exercicios02Classes.questao04;

public class Gabarito {
    private static final char[] GABARITO = {
            'A', 'A', 'B', 'D', 'C',
            'E', 'C', 'B', 'E', 'D',
            'C', 'B', 'E', 'A', 'D'
    };

    public char respostaQuestao(int numeroQuestao) {
        return GABARITO[numeroQuestao - 1];
    }
}