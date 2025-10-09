import java.util.ArrayList;
import java.util.Arrays;
import java.util.Scanner;

import static java.lang.Math.pow;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        /*
        Lista de questões retiradas do livro: Algoritmos Programação para Iniciantes. Gilvan Vilarim 2017.

        1. Ler uma matriz 5x5 e gerar outra em que cada elemento é o cubo do elemento
        respectivo na matriz original. Imprima depois o elemento do meio dessa nova matriz.
        */
        System.out.println("1° - Questão");


        int[][] matriz1 = new int[5][5];
        int[][] matriz11 = new int[5][5];


        for (int i=0;i<5;i++) {
            for (int j=0;j<5;j++) {
                System.out.printf("●Escreva o valor matriz[%d][%d]: ", i+1, j+1);
                matriz1[i][j] = sc.nextInt();
            }
        }

        System.out.println("\n●Matriz escrita:");
        for (int i=0;i<5;i++) {
            for (int j=0;j<5;j++) {
                System.out.printf("%d", matriz1[i][j]);
                if (j<4) {
                    System.out.print(" ~ ");
                }
            }
            System.out.println("\n");
        }

        System.out.println("\n●Matriz ao cubo:");
        for (int i=0;i<5;i++) {
            for (int j=0;j<5;j++) {
                matriz11[i][j] = (matriz1[i][j] * matriz1[i][j] * matriz1[i][j]);
                System.out.printf("%d", matriz11[i][j]);
                if (j<4) {
                    System.out.print(" ~ ");
                }
            }
            System.out.println("\n");
        }

        System.out.printf("●Valor do meio da matriz ao cubo: %d.\n\n", matriz11[2][2]);


        /*
        2. Faça um algoritmo para ler uma matriz 3x3 real e imprimir a soma dos elementos da
        diagonal principal. Generalize para uma matriz NxN (2x2, 3x3, 4x4... NxN).
        */
        System.out.println("2° - Questão");

        float[][] matriz2 = new float[3][3];
        float diagonal2 = 0;

        for (int i=0;i<3;i++) {
            for (int j=0;j<3;j++) {
                System.out.printf("●Escreva o valor matriz[%d][%d]: ", i+1, j+1);
                matriz2[i][j] = sc.nextFloat();
            }
        }

        System.out.println("\n●Matriz escrita:");
        for (int i=0;i<3;i++) {
            for (int j=0;j<3;j++) {
                System.out.printf("%.2f", matriz2[i][j]);
                if (i == j) {
                    diagonal2 += matriz2[i][j];
                }
                if (j<2) {
                    System.out.print(" ~ ");
                }
            }
            System.out.println("\n");
        }

        System.out.printf("\n●Soma da diagonal da matriz: %.2f.\n\n", diagonal2);

        /*
        3. Ler uma matriz 4x3 real e imprimir a soma dos elementos de uma linha fornecida pelo
        usuário.
        */
        System.out.println("3° - Questão");

        float[][] matriz3 = new float[4][3];
        String opc;
        float soma3 = 0;

        for (int i=0;i<4;i++) {
            for (int j=0;j<3;j++) {
                System.out.printf("●Escreva o valor matriz[%d][%d]: ", i+1, j+1);
                matriz3[i][j] = sc.nextFloat();
            }
        }

        System.out.println("\n●Matriz escrita:");
        for (int i=0;i<4;i++) {
            for (int j=0;j<3;j++) {
                System.out.printf("%.2f", matriz3[i][j]);
                if (j<2) {
                    System.out.print(" ~ ");
                }
            }
            System.out.println("\n");
        }

        while (true) {
            soma3 = 0;
            System.out.print("●Digite a linha que você quer ver a soma (1-4): ");
            opc = sc.next();

            if (opc.equals("1")) {
                for (int j = 0; j < 3; j++) {
                    soma3 += matriz3[0][j];
                }
                System.out.printf("\n●A soma da linha 1 é igual: %.2f.\n", soma3);
            } else if (opc.equals("2")) {
                for (int j = 0; j < 3; j++) {
                    soma3 += matriz3[1][j];
                }
                System.out.printf("\n●A soma da linha 2 é igual: %.2f.\n", soma3);
            } else if (opc.equals("3")) {
                for (int j = 0; j < 3; j++) {
                    soma3 += matriz3[2][j];
                }
                System.out.printf("\n●A soma da linha 3 é igual: %.2f.\n", soma3);
            } else if (opc.equals("4")) {
                for (int j = 0; j < 3; j++) {
                    soma3 += matriz3[3][j];
                }
                System.out.printf("\n●A soma da linha 4 é igual: %.2f.\n", soma3);
            } else {
                System.out.println("Escreva um número de 1 - 4.");
                break;
            }
        }

        /*
        4. Faça um algoritmo para criar e exibir a matriz identidade 4x4. Não é permitido que o
        usuário insira valores, a matriz deverá ser construída automaticamente através de laços.
        Ex:
        */
        System.out.println("4° - Questão");

        int[][] matriz4 = new int[4][4];

        for (int i = 0;i<4;i++) { // Criação da matriz
            for (int j = 0;j<4;j++) {
                if (i == j) {
                    matriz4[i][j] = 1;
                } else {
                    matriz4[i][j] = 0;
                }
            }
        }

        System.out.println("\n●Matriz impressa:");
        for (int i=0;i<4;i++) {
            for (int j=0;j<4;j++) {
                System.out.print(matriz4[i][j]);
                if (j<3) {
                    System.out.print(" ~ ");
                }
            }
            System.out.println("\n");
        }

        /*
        5. Crie uma matriz 7x8 onde cada elemento é a soma dos índices da sua posição dentro da
        matriz.
        */
        System.out.println("5° - Questão");

        int[][] matriz5 = new int[7][8];

        for (int i = 0;i<7;i++) { // Criação da matriz
            for (int j = 0;j<8;j++) {
                matriz5[i][j] = i+j+2; //O +2 é para compensar que começa no 0
            }
        }

        System.out.println("\n●Matriz escrita:");
        for (int i=0;i<7;i++) {
            for (int j=0;j<8;j++) {
                System.out.print(matriz5[i][j]);
                if (j<7) {
                    System.out.print(" ~ ");
                }
            }
            System.out.println("\n");
        }

        /*
        6. Faça um algoritmo para ler duas matrizes reais A e B 5x5, e criar uma matriz C de modo
        que: Cij = 1 se Aij da matriz A existe em algum lugar na matriz B; Cij = 0 se Aij da matriz A
        não existir em B
        */
        System.out.println("6° - Questão");

        int[][] matriz6a = new int[5][5];
        int[][] matriz6b = new int[5][5];
        int[][] matriz6c = new int[5][5];
        char vez = 'A';


        for (int i = 0; i < 5; i++) { // Inputs para pegar os valores da matriz A
            for (int j = 0; j < 5; j++) {
                    System.out.printf("●Escreva o valor da matriz A[%d][%d]: ", i + 1, j + 1);
                    matriz6a[i][j] = sc.nextInt();
            }
        }

        System.out.print("\n");
        for (int i = 0; i < 5; i++) { // Inputs para pegar os valores da matriz B
            for (int j = 0; j < 5; j++) {
                System.out.printf("●Escreva o valor da matriz B[%d][%d]: ", i + 1, j + 1);
                matriz6b[i][j] = sc.nextInt();
            }
        }

        boolean apareceu = false;

        for (int l = 0; l < 5; l++) {
            for (int v = 0; v < 5; v++) {
                apareceu = false;
                for (int m = 0; m < 5 && !apareceu; m++) {
                    for (int k = 0; k < 5; k++) {
                        if (matriz6a[l][v] == matriz6b[m][k]) {
                            apareceu = true;
                            break;
                        }
                    }
                }
                matriz6c[l][v] = apareceu ? 1 : 0;
            }
        }

        for (int n = 0;n<3;n++) {
            System.out.printf("\n●Matriz %s escrita:\n", vez);
            for (int i = 0; i < 5; i++) {
                for (int j = 0; j < 5; j++) {
                    if (vez == 'A') {
                        System.out.print(matriz6a[i][j]);
                    } else if (vez == 'B') {
                        System.out.print(matriz6b[i][j]);
                    } else if (vez == 'C') {
                        System.out.print(matriz6c[i][j]);
                    }
                    if (j < 4) {
                        System.out.print(" ~ ");
                    }
                }
                System.out.println("\n");
            }
            if (n == 0) {
                vez = 'B';
            } else {
                vez = 'C';
            }
            System.out.println("\n");
        }

        /*
        7. Faça um algoritmo para ler um vetor com 20 elementos inteiros. Modifique o vetor de
        modo que o primeiro elemento passe para a última posição, e desloque todos os outros
        elementos uma posição para a esquerda. Imprima depois o vetor. Ex.:
         */
        System.out.println("7° - Questão");

        int[] vetor = new int[20];

        for (int i = 0;i < 20; i++) {
            System.out.printf("●Escreva o valor do vetor[%d]: ", i + 1);
            vetor[i] = sc.nextInt();
        }

        System.out.print("\n");

        for (int i = 0;i < 20; i++) {
            System.out.printf("●Vetor[%d] antes = %d\n", i + 1, vetor[i]);
        }

        System.out.print("\n");
        int a = vetor[0];

        for (int i = 0;i < 20; i++) {
            if (i < 19) {
                vetor[i] = vetor[i+1];
            } else {
                vetor[i] = a;
            }
            System.out.printf("●Vetor[%d] agora = %d\n", i + 1, vetor[i]);
        }

        /*
        8. Uma matriz é triangular superior se todos os elementos abaixo da diagonal principal são
        0. Ler uma matriz 4x4 e exibir uma mensagem dizendo se ela é ou não é triangular
        superior (link matriz superior).
         */
        System.out.println("8° - Questão");

        int[][] matriz8 = new int[4][4];

        for (int i=0;i<4;i++) {
            for (int j=0;j<4;j++) {
                System.out.printf("●Escreva o valor matriz[%d][%d]: ", i+1, j+1);
                matriz8[i][j] = sc.nextInt();
            }
        }

        boolean triSuper = true;

        System.out.println("\n●Matriz escrita:");
        for (int i=0;i<4;i++) {
            for (int j=0;j<4;j++) {
                System.out.print(matriz8[i][j]);
                if (j<3) {
                    System.out.print(" ~ ");
                }
                if (i>j && (matriz8[i][j] != 0)) {
                    triSuper = false;
                }
            }
            System.out.println("\n");
        }


        System.out.printf("\n●Essa matriz é triangular superior: %B.", triSuper);

        /*
        9. A empresa Pregotex Corporation possui uma tabela para representar as vendas dos seus
        produtos (em barris) durante o ano. Cada linha representa um produto e as colunas são
        os meses do ano. Veja o exemplo:

        Produto Jan Fev Mar Abr Mai Jun Jul Ago Set Out Nov Dez
        Prego 1200 1250 1300 1300 1310 1280 1290 1310 1340 1345 1300 1280
        Porca 3100 3150 3150 3200 3230 3240 3200 3399 3340 3345 3280 3250
        Arruela 2500 2640 2630 2700 2710 2690 2670 2690 2700 2710 2650 2590
        Parafuso 3000 2980 2995 3004 3000 3100 3150 3200 3250 3230 3140 2999

        Faça um algoritmo que leia uma tabela deste tipo e depois escreva:
        a) O total de venda anual de cada produto;
        b) O total de venda da empresa em cada mês;
        */
        System.out.println("9° - Questão");

        int[][] matriz9 = new int[4][12];
        String opc9 = "";
        int linha;
        int coluna;
        int soma;

        while (!opc.equals("0")) {
            System.out.println("--------------------------------------------");
            System.out.println("[1] Ver a matriz");
            System.out.println("[2] Escrever a matriz");
            System.out.println("[3] Total de venda anual de certo produto");
            System.out.println("[4] Total de venda da empresa em certo mês");
            System.out.println("[0] Sair");
            System.out.println("--------------------------------------------");
            System.out.print("[?] >>> ");
            opc = sc.next();

            switch (opc) {
                case "1":
                    System.out.println("\n●Matriz escrita:");
                    for (int i=0;i<4;i++) {
                        for (int j=0;j<12;j++) {
                            System.out.print(matriz9[i][j]);
                            if (j<11) {
                                System.out.print(" ~ ");
                            }
                        }
                        System.out.println("\n");
                    }
                    break;
                case "2":
                    for (int i=0;i<4;i++) {
                        for (int j=0;j<12;j++) {
                            System.out.printf("●Escreva o valor matriz[%d][%d]: ", i+1, j+1);
                            matriz9[i][j] = sc.nextInt();
                        }
                        System.out.print("\n");
                    }
                    break;
                case "3":
                    System.out.print("\n●Escolha uma linha de 1 - 4 (em número): ");
                    linha = sc.nextInt();
                    soma = 0;
                    for (int j = 0;j < 12;j++) {
                        soma += matriz9[linha-1][j];
                    }
                    System.out.printf("A venda anual do produto da linha %d é: %d.\n", linha, soma);
                    break;
                case "4":
                    System.out.print("\n●Escolha uma coluna de 1 - 12 (em número): ");
                    coluna = sc.nextInt();
                    soma = 0;
                    for (int i = 0;i < 4;i++) {
                        soma += matriz9[i][coluna-1];
                    }
                    System.out.printf("A venda mensal do produto da coluna %d é: %d.\n", coluna, soma);
                    break;
            }
        }
    }
}
