import java.util.Scanner;

public class GigaObeso {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CALCULADORA SIMPLES ===");
        System.out.println("Operações disponíveis: +, -, *, /");
        System.out.println("----------------------------");

        try {
            // Solicitar os dois números inteiros
            System.out.print("Digite o primeiro número inteiro: ");
            int num1 = scanner.nextInt();

            System.out.print("Digite o segundo número inteiro: ");
            int num2 = scanner.nextInt();

            // Consumir a quebra de linha pendente
            scanner.nextLine();

            // Solicitar a operação
            System.out.print("Digite a operação (+, -, *, /): ");
            String operacao = scanner.nextLine().trim();

            // Realizar a operação solicitada
            int resultadoInt = 0;
            double resultadoDouble = 0.0;
            boolean operacaoValida = true;
            boolean divisaoPorZero = false;

            switch (operacao) {
                case "+":
                    resultadoInt = num1 + num2;
                    System.out.println("\nResultado: " + num1 + " + " + num2 + " = " + resultadoInt);
                    break;

                case "-":
                    resultadoInt = num1 - num2;
                    System.out.println("\nResultado: " + num1 + " - " + num2 + " = " + resultadoInt);
                    break;

                case "*":
                    resultadoInt = num1 * num2;
                    System.out.println("\nResultado: " + num1 + " * " + num2 + " = " + resultadoInt);
                    break;

                case "/":
                    if (num2 == 0) {
                        divisaoPorZero = true;
                        System.out.println("\nErro: Não é possível dividir por zero!");
                    } else {
                        resultadoDouble = (double) num1 / num2;
                        System.out.println("\nResultado: " + num1 + " / " + num2 + " = " + resultadoDouble);
                    }
                    break;

                default:
                    operacaoValida = false;
                    System.out.println("\nErro: Operação '" + operacao + "' não é válida!");
                    System.out.println("Operações válidas: +, -, *, /");
                    break;
            }

        } catch (java.util.InputMismatchException e) {
            System.out.println("\nErro: Por favor, digite apenas números inteiros válidos!");
        } catch (Exception e) {
            System.out.println("\nOcorreu um erro inesperado: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}