package exercicios02Classes.questao03;

import exercicios02Classes.questao02.Data;

import java.util.Locale;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US);

        Data dataVoo = new Data(29, 11, 2026);

        System.out.printf("Número voo: ");
        int numeroVoo = sc.nextInt();

        Voo voo = new Voo(numeroVoo, dataVoo);

        //nenhuma cadeira ocopada
        if(voo.proximoLivre() == 0){
            System.out.printf("O voo esta lotado");
        } else {
            System.out.printf("A proxima cadeira livre é a " + voo.proximoLivre());
        }

        //ocupando a primeira cadeira
        voo.ocupa(1);
        System.out.println();

        if(voo.proximoLivre() == 0){
            System.out.printf("O voo esta lotado");
        } else {
            System.out.printf("A proxima cadeira livre é a " + voo.proximoLivre());
        }

        System.out.println();
        System.out.printf("O numero de cadeiaras vagas é de: " + voo.vagas());

        //verificando se a segunda cadeira ta ocupada
        System.out.println();
        if(!voo.verifica(2))
            voo.ocupa(2);

        if(voo.proximoLivre() == 0){
            System.out.printf("O voo esta lotado");
        } else {
            System.out.printf("A proxima cadeira livre é a " + voo.proximoLivre());
        }

        sc.close();
    }
}
