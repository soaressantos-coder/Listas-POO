package exercicios04Polimorfismo.questao03;

import exercicios04Polimorfismo.questao02.Caminhao;
import exercicios04Polimorfismo.questao02.CaminhaoAlfa;
import exercicios04Polimorfismo.questao02.CaminhaoBeta;
import exercicios04Polimorfismo.questao02.Pluviometro;

public class ControleTransporte extends Controle {
    private static Caminhao[] caminhoes = new Caminhao[10];
    private static Pluviometro[][] cargas = new Pluviometro[10][];
    private static int[] quantidadesCarga = new int[10];
    private static int totalCaminhoes = 0;

    public static void selecionarCaminhaoMaisApto() {
        totalCaminhoes = 0;

        while (true) {
            String tipoCaminhao = leString().trim();
            if ("Fim".equalsIgnoreCase(tipoCaminhao)) {
                break;
            }

            int qtdPluviometros = leInteiro();
            Caminhao caminhao = null;

            if ("Alfa".equalsIgnoreCase(tipoCaminhao)) {
                caminhao = new CaminhaoAlfa(qtdPluviometros);
            } else if ("Beta".equalsIgnoreCase(tipoCaminhao)) {
                caminhao = new CaminhaoBeta(qtdPluviometros);
            }

            if (caminhao != null) {
                garantirCapacidade();
                Pluviometro[] inseridos = new Pluviometro[qtdPluviometros];
                int qtdInseridos = 0;

                for (int i = 0; i < qtdPluviometros; i++) {
                    String tipoPluviometro = leString().trim();
                    Pluviometro p = new Pluviometro(tipoPluviometro);
                    if (caminhao.inserePluviometro(p)) {
                        inseridos[qtdInseridos] = p;
                        qtdInseridos++;
                    }
                }

                caminhoes[totalCaminhoes] = caminhao;
                cargas[totalCaminhoes] = inseridos;
                quantidadesCarga[totalCaminhoes] = qtdInseridos;
                totalCaminhoes++;
            }
        }

        int melhorIndice = -1;
        int maiorCapacidade = -1;

        for (int i = 0; i < totalCaminhoes; i++) {
            int somaCapacidade = 0;
            for (int j = 0; j < quantidadesCarga[i]; j++) {
                somaCapacidade += cargas[i][j].getCapacidade();
            }
            if (somaCapacidade > maiorCapacidade) {
                maiorCapacidade = somaCapacidade;
                melhorIndice = i;
            }
        }

        if (melhorIndice != -1) {
            String nomeTipo = caminhoes[melhorIndice] instanceof CaminhaoAlfa ? "Alfa" : "Beta";
            System.out.println(nomeTipo);
            for (int i = 0; i < quantidadesCarga[melhorIndice]; i++) {
                System.out.println(cargas[melhorIndice][i].getTipo());
            }
        }
    }

    private static void garantirCapacidade() {
        if (totalCaminhoes == caminhoes.length) {
            int novoTamanho = caminhoes.length * 2;
            Caminhao[] novosCaminhoes = new Caminhao[novoTamanho];
            Pluviometro[][] novasCargas = new Pluviometro[novoTamanho][];
            int[] novasQuantidades = new int[novoTamanho];

            for (int i = 0; i < caminhoes.length; i++) {
                novosCaminhoes[i] = caminhoes[i];
                novasCargas[i] = cargas[i];
                novasQuantidades[i] = quantidadesCarga[i];
            }

            caminhoes = novosCaminhoes;
            cargas = novasCargas;
            quantidadesCarga = novasQuantidades;
        }
    }
}