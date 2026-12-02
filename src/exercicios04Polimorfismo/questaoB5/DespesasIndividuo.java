package exercicios04Polimorfismo.questaoB5;

public class DespesasIndividuo {
    private String cpf;
    private DespesaMes[] despesas;

    public DespesasIndividuo(String cpf, DespesaMes[] despesas) {
        this.cpf = cpf;
        this.despesas = despesas;
    }

    public String getCPF() {
        return cpf;
    }

    public DespesaMes totalizaMes(int mes) {
        float total = 0f;
        if (despesas != null) {
            for (DespesaMes despesa : despesas) {
                if (despesa != null && despesa.getMes() == mes) {
                    total += despesa.getValor();
                }
            }
        }
        return new DespesaMes(mes, total);
    }
}
