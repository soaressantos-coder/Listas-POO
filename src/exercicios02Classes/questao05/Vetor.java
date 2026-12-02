package exercicios02Classes.questao05;

public class Vetor {
    private String[] elementos;
    private int quantidade;

    public Vetor(int tamanhoInicial) {
        this.elementos = new String[tamanhoInicial];
        this.quantidade = 0;
    }

    public void insert(String valor) {
        if (quantidade == elementos.length) {
            int novoTamanho = elementos.length == 0 ? 1 : elementos.length * 2;
            String[] novoArray = new String[novoTamanho];
            for (int i = 0; i < elementos.length; i++) {
                novoArray[i] = elementos[i];
            }
            elementos = novoArray;
        }
        elementos[quantidade] = valor;
        quantidade++;
    }

    public String get(int posicao) {
        if (posicao < 0 || posicao >= quantidade) {
            return null;
        }
        return elementos[posicao];
    }

    public int size() {
        return quantidade;
    }
}