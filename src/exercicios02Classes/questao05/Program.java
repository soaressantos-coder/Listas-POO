package exercicios02Classes.questao05;

public class Program {
    public static void main(String[] args) {
        Vetor vetor = new Vetor(2);

        vetor.insert("A");
        vetor.insert("B");
        vetor.insert("C");

        System.out.println("Size: " + vetor.size());
        System.out.println("Posicao 0: " + vetor.get(0));
        System.out.println("Posicao 2: " + vetor.get(2));
        System.out.println("Posicao 3: " + vetor.get(3));
        System.out.println("Posicao -1: " + vetor.get(-1));
    }
}