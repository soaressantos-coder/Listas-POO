package exercicios03Heranca.questao01;

import exercicios02Classes.questao02.Data;
import exercicios02Classes.questao03.Voo;

public class VooEspecial extends Voo {
    private int totalVagas;
    private int vagasFumantes;
    private boolean[] assentosOcupados;

    public VooEspecial(Integer numeroVoo, Data dataVoo, int totalVagas, int vagasFumantes) {
        super(numeroVoo, dataVoo);
        if (totalVagas < 0 || vagasFumantes < 0 || vagasFumantes > totalVagas) {
            throw new IllegalArgumentException("Quantidade de vagas invalida.");
        }
        this.totalVagas = totalVagas;
        this.vagasFumantes = vagasFumantes;
        this.assentosOcupados = new boolean[totalVagas];
    }

    public int maxVagas() {
        return totalVagas;
    }

    public int cadeirasFumantes() {
        return vagasFumantes;
    }

    public char tipo(int cadeira) {
        if (cadeira < 1 || cadeira > totalVagas) {
            throw new IllegalArgumentException("Cadeira fora do intervalo permitido.");
        }
        int inicioFumantes = totalVagas - vagasFumantes + 1;
        return cadeira >= inicioFumantes ? 'F' : 'N';
    }

    @Override
    public int proximoLivre() {
        for (int i = 0; i < assentosOcupados.length; i++) {
            if (!assentosOcupados[i]) {
                return i + 1;
            }
        }
        return 0;
    }

    @Override
    public boolean verifica(int cadeira) {
        if (cadeira < 1 || cadeira > assentosOcupados.length) {
            return false;
        }
        return assentosOcupados[cadeira - 1];
    }

    @Override
    public boolean ocupa(int cadeira) {
        if (cadeira < 1 || cadeira > assentosOcupados.length || assentosOcupados[cadeira - 1]) {
            return false;
        }
        assentosOcupados[cadeira - 1] = true;
        return true;
    }

    @Override
    public int vagas() {
        int livres = 0;
        for (boolean ocupada : assentosOcupados) {
            if (!ocupada) {
                livres++;
            }
        }
        return livres;
    }
}
