package exercicios04Polimorfismo.questao02;

public class Program {
    public static void main(String[] args) {
        CaminhaoAlfa alfa = new CaminhaoAlfa(4);
        System.out.println("Alfa p1: " + alfa.inserePluviometro(new Pluviometro("C")));
        System.out.println("Alfa p2: " + alfa.inserePluviometro(new Pluviometro("C")));
        System.out.println("Alfa p3: " + alfa.inserePluviometro(new Pluviometro("B")));

        CaminhaoBeta beta = new CaminhaoBeta(4);
        System.out.println("Beta p1: " + beta.inserePluviometro(new Pluviometro("A")));
        System.out.println("Beta p2: " + beta.inserePluviometro(new Pluviometro("A")));
        System.out.println("Beta p3: " + beta.inserePluviometro(new Pluviometro("B")));
    }
}
