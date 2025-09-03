import java.util.Scanner;

public class Ibra {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int idade = 0;
        boolean idadeValida = false;

        System.out.println("=== VERIFICAÇÃO DE IDADE E ACESSO ===");
        System.out.println("--------------------------------------");

        // Laço de repetição para garantir que o usuário insira uma idade válida
        while (!idadeValida) {
            try {
                System.out.print("Digite sua idade (um número positivo): ");
                idade = scanner.nextInt();

                // Validar se a idade é um número positivo
                if (idade < 0) {
                    System.out.println("Erro: A idade não pode ser negativa. Tente novamente.\n");
                } else {
                    idadeValida = true; // Idade é válida, podemos sair do loop
                }
            } catch (java.util.InputMismatchException e) {
                System.out.println("Erro: Por favor, digite um número válido para a idade.\n");
                scanner.next(); // Limpar o buffer do scanner
            }
        }

        // Verificar se o acesso é permitido ou negado
        if (idade < 18) {
            System.out.println("\nAcesso negado. Você é menor de idade.");
        } else {
            System.out.println("\nAcesso permitido. Você é maior de idade.");
        }

        scanner.close();
    }
}


