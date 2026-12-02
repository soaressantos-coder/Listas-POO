package exercicios02Classes.questao01;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        System.out.printf("Digite seu nome: ");
        String nome = sc.nextLine();

        System.out.printf("Digite sua matricula: ");
        int matricula = sc.nextInt();

        System.out.printf("Digite a nota da 1° prova: ");
        double nota = sc.nextDouble();

        System.out.printf("Digite a nota da 2° prova: ");
        double nota2 = sc.nextDouble();

        System.out.printf("Digite a nota do trabalho: ");
        double notaTrabalho = sc.nextDouble();

        Alunos aluno1 = new Alunos(matricula, nome, nota, nota2, notaTrabalho);

        aluno1.media();
        aluno1.finalNecessaria();
    }
}
