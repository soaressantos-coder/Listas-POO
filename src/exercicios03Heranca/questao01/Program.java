package exercicios03Heranca.questao01;
import exercicios02Classes.questao02.Data;

public class Program {
    public static void main(String[] args) {
        Data data = new Data(10, 12, 2026);
        VooEspecial voo = new VooEspecial(101, data, 10, 3);

        voo.ocupa(1);
        voo.ocupa(8);

        System.out.println("Max vagas: " + voo.maxVagas());
        System.out.println("Cadeiras fumantes: " + voo.cadeirasFumantes());
        System.out.println("Proximo livre: " + voo.proximoLivre());
        System.out.println("Vagas livres: " + voo.vagas());
        System.out.println("Cadeira 1 ocupada: " + voo.verifica(1));
        System.out.println("Tipo cadeira 1: " + voo.tipo(1));
        System.out.println("Tipo cadeira 8: " + voo.tipo(8));
    }
}
