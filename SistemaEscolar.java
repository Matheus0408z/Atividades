import java.text.DecimalFormat;
import java.util.InputMismatchException;
import java.util.Scanner;

public class SistemaEscolar {

    private static final int TOTAL_BIMESTRES = 8;
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double[] notas = new double[TOTAL_BIMESTRES];

        System.out.println("====== Sistema Escolar - Cálculo de Médias ======\n");

        // Leitura das 8 notas com validação
        for (int i = 0; i < TOTAL_BIMESTRES; i++) {
            notas[i] = lerNota(scanner, i + 1);
        }

        // Cálculo das médias
        double mediaSemestre1 = calcularMedia(notas, 0, 4);
        double mediaSemestre2 = calcularMedia(notas, 4, 8);
        double mediaFinal = (mediaSemestre1 + mediaSemestre2) / 2.0;

        // Exibição dos resultados
        exibirResultados(notas, mediaSemestre1, mediaSemestre2, mediaFinal);

        scanner.close();
    }

    // Método para ler uma nota com validação
    private static double lerNota(Scanner scanner, int numeroNota) {
        double nota = -1;

        while (true) {
            try {
                System.out.print("Digite a nota do " + numeroNota + "º bimestre (0 a 10): ");
                nota = scanner.nextDouble();

                if (nota < 0 || nota > 10) {
                    System.out.println("⚠️  A nota deve estar entre 0 e 10. Tente novamente.\n");
                } else {
                    break;
                }

            } catch (InputMismatchException e) {
                System.out.println("⚠️  Entrada inválida! Digite um número válido.\n");
                scanner.next(); // limpa o buffer
            }
        }

        return nota;
    }

    // Método para calcular média de uma faixa do array
    private static double calcularMedia(double[] notas, int inicio, int fim) {
        double soma = 0;
        for (int i = inicio; i < fim; i++) {
            soma += notas[i];
        }
        return soma / (fim - inicio);
    }

    // Método para exibir os resultados formatados
    private static void exibirResultados(double[] notas, double mediaSemestre1, double mediaSemestre2, double mediaFinal) {
        System.out.println("\n===== Boletim Escolar =====\n");

        System.out.println("1º Semestre:");
        for (int i = 0; i < 4; i++) {
            System.out.println(" - " + (i + 1) + "º Bimestre: " + df.format(notas[i]));
        }
        System.out.println("Média do 1º Semestre: " + df.format(mediaSemestre1));
        System.out.println("-----------------------------");

        System.out.println("2º Semestre:");
        for (int i = 4; i < 8; i++) {
            System.out.println(" - " + (i - 3) + "º Bimestre: " + df.format(notas[i]));
        }
        System.out.println("Média do 2º Semestre: " + df.format(mediaSemestre2));
        System.out.println("-----------------------------");

        System.out.println("MÉDIA FINAL DO ANO: " + df.format(mediaFinal));

        if (mediaFinal >= 6.0) {
            System.out.println("✅ Situação: APROVADO");
        } else {
            System.out.println("❌ Situação: REPROVADO");
        }

        System.out.println("\n=========================================");
    }
}
