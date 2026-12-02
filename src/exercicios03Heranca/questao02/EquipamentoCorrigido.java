package exercicios03Heranca.questao02;

public class EquipamentoCorrigido extends Equipamento {
    private Integer mesCorrente;
    private Integer[] mesCompra;

    public EquipamentoCorrigido(Integer numeroEquipamentos) {
        super(numeroEquipamentos);
        this.mesCorrente = 1;
        this.mesCompra = new Integer[numeroEquipamentos];
    }

    public EquipamentoCorrigido(Integer numeroEquipamentos, Integer mesCorrente) {
        super(numeroEquipamentos);
        this.mesCorrente = 1;
        this.mesCompra = new Integer[numeroEquipamentos];
    }

    public Integer getMesCompra(Integer numero) {
        return mesCompra[numero];
    }

    public void setMesCompra(Integer numero, Integer mes) {
        mesCompra[numero] = mes;
    }

    public void corrige(Integer percentual) {
        for (int i = 0; i < getNumeroEquipamentos(); i++) {
            if (mesCompra[i] != null && mesCompra[i].equals(mesCorrente) && getValor(i) != null) {
                int valorAtual = getValor(i);
                int novoValor = valorAtual + (valorAtual * percentual) / 100;
                setValor(i, novoValor);
            }
        }
        mesCorrente = mesCorrente == 12 ? 1 : mesCorrente + 1;
    }

    public void substitui(EquipamentoCorrigido outro) {
        if (this.getNumeroEquipamentos().equals(outro.getNumeroEquipamentos())) {
            for (int i = 0; i < getNumeroEquipamentos(); i++) {
                this.setValor(i, outro.getValor(i));
                this.mesCompra[i] = outro.getMesCompra(i);
            }
        }
    }
}
