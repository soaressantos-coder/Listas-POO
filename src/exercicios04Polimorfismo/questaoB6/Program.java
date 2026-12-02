package exercicios04Polimorfismo.questaoB6;

import exercicios04Polimorfismo.questaoB5.DespesaDia;
import exercicios04Polimorfismo.questaoB5.DespesaMes;
import exercicios04Polimorfismo.questaoB5.DespesasIndividuo;

public class Program {
    public static void main(String[] args) {
        DespesasIndividuo d1 = new DespesasIndividuo("111.111.111-11", new DespesaMes[]{
                new DespesaMes(3, 500.0f),
                new DespesaDia(10, 3, 200.0f)
        });
        DespesasIndividuo d2 = new DespesasIndividuo("222.222.222-22", new DespesaMes[]{
                new DespesaMes(3, 1200.0f)
        });

        CorrentistaDespesa[] lista = {
                new CorrentistaDespesa("111.111.111-11", 800.0f, d1),
                new CorrentistaDespesa("222.222.222-22", 1000.0f, d2),
                new CorrentistaDespesa("333.333.333-33", 700.0f, d1)
        };

        CorrentistaDespesa[] aptos = CorrentistaDespesa.filtroDeMarco(lista);

        for (CorrentistaDespesa c : aptos) {
            System.out.println("CPF: " + c.getCpf() + " | Saldo: " + c.getSaldo());
        }
    }
}