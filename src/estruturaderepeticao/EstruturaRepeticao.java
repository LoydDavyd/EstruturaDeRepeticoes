package estruturaderepeticao;

import java.util.Scanner;

public class EstruturaRepeticao {
    public static void main(String[] args){
                Scanner scanner = new Scanner(System.in);

                // Receber nome
                System.out.print("Digite seu nome: ");
                String nome = scanner.nextLine();

                // Receber número positivo
                System.out.print("Digite um número positivo: ");
                int n = scanner.nextInt();

                // Crescente (0 até n)
                System.out.println("\nCrescente:");
                int i = 0;
                while (i <= n) {
                    System.out.print(i + " ");
                    i++;
                }

                // Decrescente (n até 0)
                System.out.println("\n\nDecrescente:");
                for (int j = n; j >= 0; j--) {
                    System.out.print(j + " ");
                }

                // Exibir nome
                System.out.println("\n");

                if (nome.length() > 6) {
                    System.out.println("Nome repetido:");
                    for (int k = 0; k < n; k++) {
                        System.out.println(nome);
                    }
                } else {
                    System.out.println("Nome:");
                    System.out.println(nome);
                }

                scanner.close();
            }
        }