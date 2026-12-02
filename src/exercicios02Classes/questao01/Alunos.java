package exercicios02Classes.questao01;

public class Alunos {
    private static final Double PESO_PROVA = 2.5;
    private static final Double PESO_TRABALHO = 2.0;
    private static final Double PESO_TOTAL = PESO_PROVA * 2 + PESO_TRABALHO;

    private Integer matricula;
    private String nome;
    private Double nota1;
    private Double nota2;
    private Double notaTrabalho;

    public Alunos() {}
    public Alunos(Integer matricula, String nome, Double nota1, Double nota2, Double notaTrabalho) {
        this.matricula = matricula;
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.notaTrabalho = notaTrabalho;
    }

    public Integer getMatricula() {
        return matricula;
    }
    public String getNome() {
        return nome;
    }
    public Double getNota1() {
        return nota1;
    }
    public Double getNota2() {
        return nota2;
    }
    public Double getNotaTrabalho() {
        return notaTrabalho;
    }

    public double media(){
        return (notaTrabalho*PESO_TRABALHO + nota1*PESO_PROVA + nota2*PESO_PROVA) / PESO_TOTAL;
    }

    public double finalNecessaria(){
        if(media() >= 7){
            System.out.printf("Aprovado %.1f%n", 0.0);
            return 0.0;
        } else if(media() >= 4 && media() < 7){
            System.out.printf("final necessaria: %.2f%n", 10.0 - media());
            return 10 - media();
        }
        System.out.println("Reprovado");
        return 0.0;
    }
}
