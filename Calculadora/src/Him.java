import java.util.Scanner;

public class Him {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("=== CONTAGEM REGRESSIVA ===");
        System.out.println("----------------------------");

        // Solicitar um número inteiro positivo
        System.out.print("Digite um número inteiro positivo para iniciar a contagem: ");

        try {
            int numero = scanner.nextInt();

            // Verificar se o número é negativo ou zero
            if (numero <= 0) {
                System.out.println("Número inválido! A contagem não será iniciada.");
            } else {
                System.out.println("\nIniciando contagem regressiva...\n");

                // Laço de repetição para a contagem regressiva
                for (int i = numero; i >= 0; i--) {
                    if (i > 0) {
                        System.out.println("Faltam " + i + " segundos");
                    } else {
                        System.out.println("Fim da contagem!");
                    }

                    // Adicionar uma pausa de 1 segundo entre as contagens
                    try {
                        Thread.sleep(1000);
                    } catch (InterruptedException e) {
                        System.out.println("Contagem interrompida!");
                        return;
                    }
                }
            }
        } catch (java.util.InputMismatchException e) {
            System.out.println("Erro: Por favor, digite um número inteiro válido.");
        } finally {
            scanner.close();
        }
    }
}