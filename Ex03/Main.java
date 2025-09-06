package Ex03;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Fila A = new Fila();
        Fila B = new Fila();
        Fila C = null;

        
        int[] vetorA = new int[100]; 
        int[] vetorB = new int[100];
        int tamanhoA = 0;
        int tamanhoB = 0;
        int[] vetorC = null;

        int opcao;

        do {
            System.out.println("\n--- MENU ---");
            System.out.println("1 - Inserir elemento na Fila A (Lista Encadeada)");
            System.out.println("2 - Inserir elemento na Fila B (Lista Encadeada)");
            System.out.println("3 - Imprimir Fila A (Lista Encadeada)");
            System.out.println("4 - Imprimir Fila B (Lista Encadeada)");
            System.out.println("5 - Fazer MERGE (Lista Encadeada A + B -> C)");
            System.out.println("6 - Imprimir Fila C (MERGE Lista Encadeada)");
            System.out.println("7 - Inserir elemento na Fila A (Vetor)");
            System.out.println("8 - Inserir elemento na Fila B (Vetor)");
            System.out.println("9 - Fazer MERGE (Vetor A + B -> C)");
            System.out.println("10 - Imprimir Fila C (MERGE Vetor)");
            System.out.println("0 - Sair");
            System.out.print("Escolha: ");
            opcao = sc.nextInt();

            switch (opcao) {
                
                case 1:
                    System.out.print("Digite o valor para Fila A: ");
                    int valorA = sc.nextInt();
                    A.insere(valorA);
                    break;

                case 2:
                    System.out.print("Digite o valor para Fila B: ");
                    int valorB = sc.nextInt();
                    B.insere(valorB);
                    break;

                case 3:
                    System.out.print("Fila A -> ");
                    A.imprime();
                    break;

                case 4:
                    System.out.print("Fila B -> ");
                    B.imprime();
                    break;

                case 5:
                    C = MergeLista.merge(A, B);
                    System.out.println("Merge realizado! A e B foram consumidas.");
                    break;

                case 6:
                    if (C == null) {
                        System.out.println("Fila C ainda não foi criada. Faça o merge primeiro!");
                    } else {
                        System.out.print("Fila C -> ");
                        C.imprime();
                    }
                    break;

                
                case 7:
                    System.out.print("Digite o valor para Fila A (Vetor): ");
                    vetorA[tamanhoA++] = sc.nextInt();
                    break;

                case 8:
                    System.out.print("Digite o valor para Fila B (Vetor): ");
                    vetorB[tamanhoB++] = sc.nextInt();
                    break;

                case 9:
                    vetorC = MergeVetor.merge(vetorA, tamanhoA, vetorB, tamanhoB);
                    System.out.println("Merge realizado com vetores!");
                    break;

                case 10:
                    if (vetorC == null) {
                        System.out.println("Fila C ainda não foi criada. Faça o merge primeiro!");
                    } else {
                        System.out.print("Fila C -> ");
                        for (int i = 0; i < vetorC.length; i++) {
                            System.out.print(vetorC[i] + " ");
                        }
                        System.out.println();
                    }
                    break;

                case 0:
                    System.out.println("Encerrando programa...");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }

        } while (opcao != 0);

        sc.close();
    }
}
