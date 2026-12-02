package exercicios04Polimorfismo.questaoA2;

public class ItemOrcamentoComplexo extends ItemOrcamento{
    private ItemOrcamento[] subitens;

    public ItemOrcamentoComplexo(String historico, float valor, ItemOrcamento[] subitens) {
        super(historico, valor);
        this.subitens = subitens;
    }

    @Override
    public float getValor() {
        float soma = 0f;
        if (subitens != null) {
            for (ItemOrcamento item : subitens) {
                if (item != null) {
                    soma += item.getValor();
                }
            }
        }
        return soma;
    }

    public ItemOrcamento encontraItem(String historico) {
        if (subitens == null || historico == null) {
            return null;
        }
        for (ItemOrcamento item : subitens) {
            if (item != null) {
                if (historico.equals(item.getHistorico())) {
                    return item;
                }
                if (item instanceof ItemOrcamentoComplexo) {
                    ItemOrcamento encontrado = ((ItemOrcamentoComplexo) item).encontraItem(historico);
                    if (encontrado != null) {
                        return encontrado;
                    }
                }
            }
        }
        return null;
    }
}
