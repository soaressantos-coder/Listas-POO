package exercicios02Classes.questao04;

public class Prova {
    private static final double PESO_10QUESTOES_INICIAIS = 0.5;
    private static final double PESO_5QUESTOES_FINAIS = 1.0;

    private char[] respostasAluno = new char[15];
    private final Gabarito gabarito;
    private int indiceAtual = 0;

    public Prova(Gabarito gabarito) {
        this.gabarito = gabarito;
    }

    public void respostaAluno(char resposta){
        if(indiceAtual < respostasAluno.length){
            respostasAluno[indiceAtual] = Character.toUpperCase(resposta);
            indiceAtual++;
        }
    }

    public int acertos(){
        int questoesCertas = 0;
        for(int i = 0; i < respostasAluno.length; i++){
            if(respostasAluno[i] == gabarito.respostaQuestao(i + 1)){
                questoesCertas++;
            }
        }
        return questoesCertas;
    }

    public double nota(){
        double somaNota = 0.0;
        for(int i = 0; i < respostasAluno.length; i++){
            if(respostasAluno[i] == gabarito.respostaQuestao(i + 1)){
                if(i < 10)
                    somaNota += PESO_10QUESTOES_INICIAIS;
                else
                    somaNota += PESO_5QUESTOES_FINAIS;
            }
        }
        return somaNota;
    }

    public double maior(Prova aluno2) {
        int acertosAtual = this.acertos();
        int acertosOutroAluno = aluno2.acertos();
        double notaAtual = this.nota();
        double notaOutroAluno = aluno2.nota();

        if (acertosAtual > acertosOutroAluno) {
            return notaAtual;
        } else if (acertosOutroAluno > acertosAtual) {
            return notaOutroAluno;
        } else if (notaOutroAluno > notaAtual) {
            return notaOutroAluno;
        } else {
            return notaAtual;
        }
    }
}
