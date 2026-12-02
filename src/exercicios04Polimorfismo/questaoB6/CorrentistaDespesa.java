package exercicios04Polimorfismo.questaoB6;

import exercicios04Polimorfismo.questaoB5.DespesaMes;
import exercicios04Polimorfismo.questaoB5.DespesasIndividuo;

public class CorrentistaDespesa extends Correntista{
    private DespesasIndividuo despesasPrevistas;

    public CorrentistaDespesa(String cpfCliente, float saldo, DespesasIndividuo despesasPrevistas) {
        super(cpfCliente, saldo);
        this.despesasPrevistas = despesasPrevistas;
    }

    public DespesasIndividuo getDespesasPrevistas() {
        return despesasPrevistas;
    }

    public static CorrentistaDespesa[] filtroDeMarco (CorrentistaDespesa[] correntista){
        int totalAptos = 0;
        for(CorrentistaDespesa c : correntista){
            if(c != null && c.getDespesasPrevistas() != null){
                DespesaMes totalMarco = c.getDespesasPrevistas().totalizaMes(3);
                if(totalMarco.getValor() <= c.getSaldo()){
                    totalAptos++;
                }
            }
        }

        CorrentistaDespesa[] resultado = new CorrentistaDespesa[totalAptos];
        int indice = 0;
        for(CorrentistaDespesa c : correntista){
            if(c != null && c.getDespesasPrevistas() != null){
                DespesaMes totalMarco = c.getDespesasPrevistas().totalizaMes(3);
                if(totalMarco.getValor() <= c.getSaldo()){
                    resultado[indice] = c;
                    indice++;
                }
            }
        }

        return resultado;
    }
}
