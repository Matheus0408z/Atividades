import java.util.InputMismatchException;
import java.util.Scanner;
import java.text.DecimalFormat;

public class ConversorTemperatura {

    // Formato padrão de duas casas decimais
    private static final DecimalFormat df = new DecimalFormat("0.00");

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean continuar = true;

        System.out.println("====== Conversor de Temperaturas ======\n");

        while (continuar) {
            try {
                double celsius = lerTemperatura(scanner);
                exibirResultados(celsius);

                continuar = desejaContinuar(scanner);

            } catch (InputMismatchException e) {
                System.out.println("Entrada inválida! Por favor, digite um número válido.\n");
                scanner.nextLine(); // Limpa o buffer
            }
        }

        System.out.println("\nObrigado por utilizar o conversor de temperaturas. Até logo!");
        scanner.close();
    }

    // Método para ler a temperatura em Celsius
    private static double lerTemperatura(Scanner scanner) {
        System.out.print("Digite a temperatura em graus Celsius: ");
        return scanner.nextDouble();
    }

    // Método para converter e exibir os resultados
    private static void exibirResultados(double celsius) {
        double fahrenheit = converterParaFahrenheit(celsius);
        double kelvin = converterParaKelvin(celsius);

        System.out.println("\n------ Resultado da Conversão ------");
        System.out.println("Temperatura em Celsius: " + df.format(celsius) + " ºC");
        System.out.println("Temperatura em Fahrenheit: " + df.format(fahrenheit) + " ºF");
        System.out.println("Temperatura em Kelvin: " + df.format(kelvin) + " K\n");
    }

    // Método para converter Celsius para Fahrenheit
    private static double converterParaFahrenheit(double celsius) {
        return (celsius * 9 / 5) + 32;
    }

    // Método para converter Celsius para Kelvin
    private static double converterParaKelvin(double celsius) {
        return celsius + 273.15;
    }

    // Método para verificar se o usuário deseja continuar
    private static boolean desejaContinuar(Scanner scanner) {
        System.out.print("Deseja converter outra temperatura? (s/n): ");
        String resposta = scanner.next().trim().toLowerCase();
        return resposta.equals("s") || resposta.equals("sim");
    }
}
