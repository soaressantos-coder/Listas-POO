package exercicios04Polimorfismo.questao02;

public class Pluviometro {
    protected String tipo;

    public Pluviometro(String tipo) {
        this.tipo = tipo;
    }

    public String getTipo() {
        return tipo;
    }

    public int getPeso() {
        if ("A".equalsIgnoreCase(tipo)) {
            return 500;
        } else if ("B".equalsIgnoreCase(tipo)) {
            return 1000;
        } else if ("C".equalsIgnoreCase(tipo)) {
            return 2000;
        }
        return 0;
    }

    public int getCapacidade() {
        if ("A".equalsIgnoreCase(tipo)) {
            return 1000;
        } else if ("B".equalsIgnoreCase(tipo)) {
            return 2500;
        } else if ("C".equalsIgnoreCase(tipo)) {
            return 5000;
        }
        return 0;
    }
}
