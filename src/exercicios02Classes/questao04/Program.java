package exercicios02Classes.questao04;

public class Program {
    public static void main(String[] args) {
        Gabarito gabarito = new Gabarito();

        Prova aluno1 = new Prova(gabarito);
        char[] respostas1 = {'A', 'A', 'B', 'D', 'C', 'E', 'C', 'B', 'E', 'D', 'C', 'B', 'E', 'A', 'D'};
        for (char r : respostas1) {
            aluno1.respostaAluno(r);
        }

        Prova aluno2 = new Prova(gabarito);
        char[] respostas2 = {'A', 'A', 'B', 'D', 'C', 'E', 'C', 'B', 'E', 'D', 'A', 'A', 'A', 'A', 'A'};
        for (char r : respostas2) {
            aluno2.respostaAluno(r);
        }

        System.out.println("Aluno 1 - Acertos: " + aluno1.acertos() + " | Nota: " + aluno1.nota());
        System.out.println("Aluno 2 - Acertos: " + aluno2.acertos() + " | Nota: " + aluno2.nota());
        System.out.println("Maior nota: " + aluno1.maior(aluno2));
    }
}
