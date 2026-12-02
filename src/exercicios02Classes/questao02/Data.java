package exercicios02Classes.questao02;

public class Data {
    private static final String[] MES_EXTENSO = {
            "JANEIRO","FEVEREIRO","MARÇO",
            "ABRIL","MAIO","JUNHO",
            "JULHO","AGOSTO","SETEMBRO",
            "OUTUBRO","NOVEMBRO","DEZEMBRO"
    };
    private int dia;
    private int mes;
    private int ano;
    private String inString;

    public Data(int d, int m, int a) {
        if(isDataValida(d, m, a)) {
            this.dia = d;
            this.mes = m;
            this.ano = a;
        } else {
            this.dia = 1;
            this.mes = 1;
            this.ano = 1;
        }
        this.inString = String.format("%02d/%02d/%04d", dia, mes, ano);
    }

    private boolean isDataValida(int d, int m, int a) {
        if(a < 1 || m < 1 || m > 12 || d < 1 || d > 31) return false;
        int[] diasNoMes = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        if((a % 4 == 0 && a % 100 != 0) || (a % 400 == 0)) diasNoMes[1] = 29;
        return d<=diasNoMes[m-1];
    }

    public int compara(Data cd) {
        if(this.inString.equals(cd.inString)) return 0;
        if(ano!=cd.ano) return ano>cd.ano ? 1 : -1;
        if(mes!=cd.mes) return mes>cd.mes ? 1 : -1;
        return dia>cd.dia ? 1 : -1;
    }

    public int getDia() {return dia;}
    public int getMes() {return mes;}
    public int getAno() {return ano;}
    public boolean isBissexto() {return (ano%4 == 0&&ano%100!=0) || (ano%400==0);}
    public String getMesExtenso(){ return MES_EXTENSO[this.mes - 1];}
    public Data clone() {return new Data(this.dia, this.mes, this.ano);}
}