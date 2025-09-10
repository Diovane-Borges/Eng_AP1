import java.util.Random;
import java.util.Scanner;

public class Matriz {
    private int linhas;
    private int colunas;
    private int [][] elementosMatriz;

    public Matriz(int linhas, int colunas) {
        this.linhas = linhas;
        this.colunas = colunas;
        this.elementosMatriz = new int [linhas][colunas];
    }

    public int getLinhas() {
        return linhas;
    }

    public int getColunas() {
        return colunas;
    }

    public void preenchimentoManual(Scanner sc) {
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                System.out.println("[" + i + "][" + j + "]");
                elementosMatriz[i][j] = Integer.parseInt(sc.nextLine());
            }
        }
    }

    public void preenchimentoAutomatico(int min, int max, long seed){
        Random rand = new Random(seed);
        for (int i = 0; i < linhas; i++) {
            for (int j = 0; j < colunas; j++) {
                elementosMatriz[i][j] = rand.nextInt(max - min + 1) + min;
            }
        }
    }

    public void removerEmPosicaoEspecifica(int i, int j){
        elementosMatriz[i][j] = 0;
    }

    public void exibirTubular(){
        System.out.println("Matriz (" + linhas + "x" + colunas + "):");
        for (int [] linha : elementosMatriz) {
            System.out.print("[ ");
            for (int valor : linha) {
                System.out.printf("%3d ", valor);
            }
            System.out.println("]");
        }
    }

    //abaixo códigos de ordenações

    public void ordenarLinhasMerge() {
        for (int i = 0; i < linhas; i++) {
            mergeSort(elementosMatriz[i], 0, elementosMatriz[i].length - 1);
        }
    }


    public void ordenarColunasBubble() {
        for (int j = 0; j < colunas; j++) {
            int[] coluna = new int[linhas];
            for (int i = 0; i < linhas; i++) coluna[i] = elementosMatriz[i][j];

            bubbleSort(coluna);

            for (int i = 0; i < linhas; i++) elementosMatriz[i][j] = coluna[i];
        }
    }


    public void ordenarMatrizComoVetorBubble() {
        int[] vetor = new int[linhas * colunas];
        int index = 0;
        for (int[] linha : elementosMatriz)
            for (int val : linha)
                vetor[index++] = val;

        bubbleSort(vetor);

        index = 0;
        for (int i = 0; i < linhas; i++)
            for (int j = 0; j < colunas; j++)
                elementosMatriz[i][j] = vetor[index++];
    }


    private void bubbleSort(int[] vetor) {
        int n = vetor.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (vetor[j] > vetor[j + 1]) {
                    int temp = vetor[j];
                    vetor[j] = vetor[j + 1];
                    vetor[j + 1] = temp;
                }
            }
        }
    }


    private void mergeSort(int[] vetor, int inicio, int fim) {
        if (inicio < fim) {
            int meio = (inicio + fim) / 2;
            mergeSort(vetor, inicio, meio);
            mergeSort(vetor, meio + 1, fim);
            merge(vetor, inicio, meio, fim);
        }
    }

    private void merge(int[] vetor, int inicio, int meio, int fim) {
        int n1 = meio - inicio + 1;
        int n2 = fim - meio;

        int[] esquerda = new int[n1];
        int[] direita = new int[n2];

        for (int i = 0; i < n1; i++) esquerda[i] = vetor[inicio + i];
        for (int j = 0; j < n2; j++) direita[j] = vetor[meio + 1 + j];

        int i = 0, j = 0, k = inicio;
        while (i < n1 && j < n2) {
            if (esquerda[i] <= direita[j]) {
                vetor[k++] = esquerda[i++];
            } else {
                vetor[k++] = direita[j++];
            }
        }

        while (i < n1) vetor[k++] = esquerda[i++];
        while (j < n2) vetor[k++] = direita[j++];
    }

}
