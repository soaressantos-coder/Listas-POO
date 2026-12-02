package exercicios02Classes.questao06;

public class VetorOrdenado {
    private String[] elementos;
    private int quantidade;

    public VetorOrdenado(int tamanhoInicial) {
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

        int i = quantidade - 1;
        while (i >= 0 && elementos[i].compareToIgnoreCase(valor) > 0) {
            elementos[i + 1] = elementos[i];
            i--;
        }
        elementos[i + 1] = valor;
        quantidade++;
    }

    public VetorOrdenado merge(VetorOrdenado outro) {
        int total = this.quantidade + outro.quantidade;
        VetorOrdenado resultado = new VetorOrdenado(total);

        for (int i = 0; i < this.quantidade; i++) {
            resultado.insert(this.elementos[i]);
        }
        for (int i = 0; i < outro.quantidade; i++) {
            resultado.insert(outro.elementos[i]);
        }

        return resultado;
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

