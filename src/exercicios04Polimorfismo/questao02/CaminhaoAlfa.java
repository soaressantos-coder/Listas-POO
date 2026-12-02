package exercicios04Polimorfismo.questao02;

public class CaminhaoAlfa extends Caminhao{
    private static final int LIMITE_PESO_KG = 5000;
    private Pluviometro[] carga;
    private int quantidadeAtual;
    private int pesoAtual;

    public CaminhaoAlfa(int quantidadeEquipamentos) {
        super(quantidadeEquipamentos);
        this.carga = new Pluviometro[quantidadeEquipamentos];
        this.quantidadeAtual = 0;
        this.pesoAtual = 0;
    }

    @Override
    public boolean inserePluviometro(Pluviometro pluviometro) {
        if (pluviometro == null || quantidadeAtual >= carga.length) {
            return false;
        }
        int novoPeso = pesoAtual + pluviometro.getPeso();
        if (novoPeso > LIMITE_PESO_KG) {
            return false;
        }
        carga[quantidadeAtual] = pluviometro;
        quantidadeAtual++;
        pesoAtual = novoPeso;
        return true;
    }
}
