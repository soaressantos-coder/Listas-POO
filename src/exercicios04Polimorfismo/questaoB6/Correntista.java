package exercicios04Polimorfismo.questaoB6;

public class Correntista {
    private String cpfCliente;
    private float saldo;

    public Correntista(String cpfCliente, float saldo) {
        this.cpfCliente = cpfCliente;
        this.saldo = saldo;
    }

    public String getCpf() {
        return cpfCliente;
    }

    public float getSaldo() {
        return saldo;
    }
}
