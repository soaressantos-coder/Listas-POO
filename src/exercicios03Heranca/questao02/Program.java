package exercicios03Heranca.questao02;

public class Program {
    public static void main(String[] args) {
        EquipamentoCorrigido eq1 = new EquipamentoCorrigido(2, 1);
        eq1.setValor(0, 1000);
        eq1.setMesCompra(0, 1);
        eq1.setValor(1, 2000);
        eq1.setMesCompra(1, 2);

        eq1.corrige(10);

        EquipamentoCorrigido eq2 = new EquipamentoCorrigido(2, 1);
        eq2.setValor(0, 500);
        eq2.setMesCompra(0, 3);
        eq2.setValor(1, 800);
        eq2.setMesCompra(1, 4);

        eq1.substitui(eq2);

        System.out.println("Qtd: " + eq1.getNumeroEquipamentos());
        System.out.println("Eq 0 - Valor: " + eq1.getValor(0) + " | Mes: " + eq1.getMesCompra(0));
        System.out.println("Eq 1 - Valor: " + eq1.getValor(1) + " | Mes: " + eq1.getMesCompra(1));
    }
}
