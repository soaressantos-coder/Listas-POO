package exercicios02Classes.questao06;

public class Program {
    public static void main(String[] args) {
        VetorOrdenado v1 = new VetorOrdenado(2);
        v1.insert("Carlos");
        v1.insert("Ana");
        v1.insert("Eduardo");

        VetorOrdenado v2 = new VetorOrdenado(2);
        v2.insert("Bruna");
        v2.insert("Diego");

        VetorOrdenado mesclado = v1.merge(v2);

        System.out.println("Size v1: " + v1.size());
        System.out.println("Size v2: " + v2.size());
        System.out.println("Size merge: " + mesclado.size());
        for (int i = 0; i < mesclado.size(); i++) {
            System.out.println("Posicao " + i + ": " + mesclado.get(i));
        }
        System.out.println("Posicao fora: " + mesclado.get(mesclado.size()));
    }
}
