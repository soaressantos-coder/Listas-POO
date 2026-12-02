package exercicios04Polimorfismo.questaoA2;

public class ItemOrcamento {
    private String historico;
    private float valor;

    public ItemOrcamento(String historico, float valor) {
        this.historico = historico;
        this.valor = valor;
    }

    public String getHistorico() {
        return historico;
    }

    public float getValor() {
        return valor;
    }
}
