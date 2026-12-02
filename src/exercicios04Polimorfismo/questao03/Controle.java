package exercicios04Polimorfismo.questao03;
import java.util.Scanner;

public class Controle {
    private static final Scanner sc = new Scanner(System.in);

    public static String leString() {
        return sc.nextLine();
    }

    public static int leInteiro() {
        int valor = Integer.parseInt(sc.nextLine().trim());
        return valor;
    }
}
