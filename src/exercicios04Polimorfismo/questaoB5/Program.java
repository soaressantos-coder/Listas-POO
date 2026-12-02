package exercicios04Polimorfismo.questaoB5;

public class Program {
    public static void main(String[] args) {
        DespesaMes[] lista = {
                new DespesaMes(5, 300.0f),
                new DespesaDia(12, 5, 45.5f),
                new DespesaDia(20, 6, 80.0f),
                new DespesaMes(5, 150.0f)
        };

        DespesasIndividuo individuo = new DespesasIndividuo("123.456.789-00", lista);
        DespesaMes totalMaio = individuo.totalizaMes(5);

        System.out.println("CPF: " + individuo.getCPF());
        System.out.println("Mes: " + totalMaio.getMes() + " | Total: " + totalMaio.getValor());
    }
}