package exercicios02Classes.questao02;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        System.out.printf("Digite o dia (dd): ");
        int dia = sc.nextInt();

        System.out.printf("Digite o mes (MM): ");
        int mes = sc.nextInt();

        System.out.printf("Digite o ano (yyyy): ");
        int ano = sc.nextInt();

        Data primeiraData = new Data(dia, mes, ano);
        Data segundaData = new Data(10,5,2025); // segunda data

        int resultado = primeiraData.compara(segundaData);

        if (resultado == 0){
            System.out.println("As datas são iguais");
        } else if(resultado == 1){
            System.out.println("A primeira data é maior");
        } else {
            System.out.println("A segunda data é maior");
        }

    }
}
