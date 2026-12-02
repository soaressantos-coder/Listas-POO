package exercicios04Polimorfismo.questao02;

public class CaminhaoBeta extends Caminhao {
    private Pluviometro[] carga;
    private int quantidadeAtual;

    public CaminhaoBeta(int quantidadeEquipamentos) {
        super(quantidadeEquipamentos);
        this.carga = new Pluviometro[quantidadeEquipamentos];
        this.quantidadeAtual = 0;
    }

    @Override
    public boolean inserePluviometro(Pluviometro pluviometro) {
        if (pluviometro == null || quantidadeAtual >= carga.length) {
            return false;
        }
        for (int i = 0; i < quantidadeAtual; i++) {
            if (carga[i].getTipo() != null && carga[i].getTipo().equalsIgnoreCase(pluviometro.getTipo())) {
                return false;
            }
        }
        carga[quantidadeAtual] = pluviometro;
        quantidadeAtual++;
        return true;
    }
}
