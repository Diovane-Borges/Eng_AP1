import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o número de linhas: ");
        int linhas = sc.nextInt();

        System.out.print("Digite o número de colunas: ");
        int colunas = sc.nextInt();

        Matriz matriz = new Matriz(linhas, colunas);

        System.out.println("\nEscolha o tipo de preenchimento:");
        System.out.println("1 - Manual");
        System.out.println("2 - Automático");
        int escolha = sc.nextInt();

        if (escolha == 1) {
            matriz.preenchimentoManual(sc);
        } else {
            System.out.print("Digite o valor mínimo: ");
            int min = sc.nextInt();

            System.out.print("Digite o valor máximo: ");
            int max = sc.nextInt();

            matriz.preenchimentoAutomatico(min, max, System.currentTimeMillis());
        }

        System.out.println("\nMatriz original:");
        matriz.exibirTubular();

        boolean continuar = true;
        while (continuar) {
            System.out.println("\nEscolha a ordenação:");
            System.out.println("1 - Ordenar Linhas (Merge Sort)");
            System.out.println("2 - Ordenar Colunas (Bubble Sort)");
            System.out.println("3 - Ordenar Matriz como Vetor (Bubble Sort)");
            System.out.println("0 - Sair");
            int opcao = sc.nextInt();

            switch (opcao) {
                case 1:
                    matriz.ordenarLinhasMerge();
                    System.out.println("Linhas ordenadas:");
                    matriz.exibirTubular();
                    break;
                case 2:
                    matriz.ordenarColunasBubble();
                    System.out.println("Colunas ordenadas:");
                    matriz.exibirTubular();
                    break;
                case 3:
                    matriz.ordenarMatrizComoVetorBubble();
                    System.out.println("Matriz ordenada como vetor:");
                    matriz.exibirTubular();
                    break;
                case 0:
                    continuar = false;
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}
