package exercicios03Heranca.questao02;

public class Equipamento {
    private Integer[] valor;

    public Equipamento(Integer numeroEquipamentos) {
        this.valor = new Integer[numeroEquipamentos];
    }

    public Integer getNumeroEquipamentos() {
        return valor.length;
    }

    public Integer getValor(Integer numero) {
        return valor[numero];
    }

    public void setValor(Integer numero, Integer valor) {
        this.valor[numero] = valor;
    }
}
