package exercicios04Polimorfismo.questaoA2;

public class Program {
    public static void main(String[] args) {
        ItemOrcamento sub1 = new ItemOrcamento("Cabo", 50.0f);
        ItemOrcamento sub2 = new ItemOrcamento("Fonte", 120.0f);
        ItemOrcamentoComplexo subComplexo = new ItemOrcamentoComplexo("Kit rede", 0.0f, new ItemOrcamento[]{
                new ItemOrcamento("Switch", 200.0f),
                new ItemOrcamento("Conector", 30.0f)
        });

        ItemOrcamentoComplexo orcamento = new ItemOrcamentoComplexo("Servidor", 0.0f, new ItemOrcamento[]{
                sub1,
                sub2,
                subComplexo
        });

        System.out.println("Total: " + orcamento.getValor());
        System.out.println("Busca Fonte: " + orcamento.encontraItem("Fonte").getHistorico());
        System.out.println("Busca Switch: " + orcamento.encontraItem("Switch").getValor());
        System.out.println("Busca Inexistente: " + orcamento.encontraItem("Inexistente"));
    }
}
