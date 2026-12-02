package exercicios02Classes.questao03;

import exercicios02Classes.questao02.Data;

public class Voo {
    private Integer numeroVoo;
    private Data dataVoo;
    private boolean[] ocupadas = new boolean[100];

    public Voo(Integer numeroVoo, Data dataVoo) {
        this.numeroVoo = numeroVoo;
        this.dataVoo = dataVoo;
    }

    public int proximoLivre(){
        for(int i=0; i<ocupadas.length; i++){
            if(!ocupadas[i])
                return i + 1;
        }
        return 0;
    }

    public boolean verifica(int cadeira){
        if(cadeira < 1 || cadeira > ocupadas.length)
            return false;
        return ocupadas[cadeira-1];
    }

    public boolean ocupa(int cadeira){
        if(cadeira < 1 || cadeira > ocupadas.length ||  ocupadas[cadeira-1])
            return false;
        ocupadas[cadeira-1] = true;
        return true;
    }

    public int vagas(){
        int livres = 0;
        for(boolean ocupado: ocupadas){
            if(!ocupado) livres++;
        }
        return livres;
    }

    public Integer getNumeroVoo() {
        return numeroVoo;
    }

    public Data getDataVoo() {
        return dataVoo.clone();
    }
}
