import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int opcao = 0;

            do {
                System.out.println("\n========================================");
                System.out.println("   CALCULADORA DE FIGURAS GEOMÉTRICAS   ");
                System.out.println("========================================");
                System.out.println("1. Calcular Área do Quadrado");
                System.out.println("2. Calcular Área do Círculo");
                System.out.println("3. Calcular Área do Triângulo");
                System.out.println("4. Sair");
                System.out.print("Escolha uma opção: ");

                try {
                    opcao = scanner.nextInt();

                    switch (opcao) {
                        case 1:
                            System.out.print("Digite o valor do lado do quadrado: ");
                            double lado = lerNumeroPositivo(scanner);
                            FiguraGeometrica quadrado = new Quadrado(lado);
                            System.out.printf("-> Área do Quadrado: %.2f%n", quadrado.calcularArea());
                            break;

                        case 2:
                            System.out.print("Digite o valor do raio do círculo: ");
                            double raio = lerNumeroPositivo(scanner);
                            FiguraGeometrica circulo = new Circulo(raio);
                            System.out.printf("-> Área do Círculo: %.2f%n", circulo.calcularArea());
                            break;

                        case 3:
                            System.out.print("Digite o valor da base do triângulo: ");
                            double base = lerNumeroPositivo(scanner);
                            System.out.print("Digite o valor da altura do triângulo: ");
                            double altura = lerNumeroPositivo(scanner);
                            FiguraGeometrica triangulo = new Triangulo(base, altura);
                            System.out.printf("-> Área do Triângulo: %.2f%n", triangulo.calcularArea());
                            break;

                        case 4:
                            System.out.println("Encerrando o programa. Até logo!");
                            break;

                        default:
                            System.out.println("Opção inválida! Escolha um número entre 1 e 4.");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Erro: Entrada inválida! Digite apenas números inteiros no menu.");
                    scanner.next();
                }
            } while (opcao != 4);
        }
    }

    private static double lerNumeroPositivo(Scanner scanner) {
        while (true) {
            try {
                double valor = scanner.nextDouble();
                if (valor <= 0) {
                    System.out.print("O valor deve ser maior que zero. Digite novamente: ");
                    continue;
                }
                return valor;
            } catch (InputMismatchException e) {
                System.out.print("Entrada inválida. Digite um número válido: ");
                scanner.next();
            }
        }
    }
}
