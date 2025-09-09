import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int [][] matriz = new int [2][2];
        int [][] matriz2 = new int [2][2];
        int [][] matriz3 = new int [2][2];
        int [][] matriz3M = new int [2][2];

        Scanner dL = new Scanner(System.in);

        System.out.println("Ingrese los números de la primera matriz:");

        for (int i = 0; i < matriz.length; i++) {
            for (int j = 0; j < matriz[i].length; j++) {
                System.out.println("Para la posición [" + i + "] [" + j + "]");
                matriz[i][j]= dL.nextInt();
            }
        }

        System.out.println("Ingrese los números de la segunda matriz:");

        for (int i = 0; i < matriz2.length; i++) {
            for (int j = 0; j < matriz2[i].length; j++) {
                System.out.println("Para la posición [" + i + "] [" + j + "]");
                matriz2[i][j]= dL.nextInt();
            }
        }

        //Suma las matrices
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {

                    matriz3[i][j] = matriz2 [i][j] + matriz [i][j];
                }
            }
        }

        //Multiplica las matrices
        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                for (int k = 0; k < 2; k++) {

                matriz3M[i][j] = matriz2 [i][j] * matriz [i][j];
                }
            }
        }

        System.out.println("Matriz sumada:");
        //Imprime la matriz sumada
        for (int i = 0; i < matriz3.length; i++) {
            for (int j = 0; j < matriz3[i].length; j++) {
                System.out.printf("%5d", matriz3[i][j]);
            }
            System.out.println();
        }

        System.out.println("Matriz multiplicada:");
        //Imprime la matriz multiplicada
        for (int i = 0; i < matriz3M.length; i++) {
            for (int j = 0; j < matriz3M[i].length; j++) {
                System.out.printf("%5d", matriz3M[i][j]);
            }
            System.out.println();
        }


        dL.close();
    }
}