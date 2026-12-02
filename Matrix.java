package Practical3;
import java.util.Scanner;
public class Matrix {
    public static void main(String[] args) {

        Scanner SC = new Scanner(System.in);
        int r1, c1, r2, c2, i, j, k;

        System.out.println("Enter the number of rows and columns of first matrix:");
        r1 = SC.nextInt();
        c1 = SC.nextInt();

        System.out.println("Enter the number of rows and columns of second matrix:");
        r2 = SC.nextInt();
        c2 = SC.nextInt();

        int mat1[][] = new int[r1][c1];
        int mat2[][] = new int[r2][c2];

        int matadd[][] = new int[r1][c1];
        int matmul[][] = new int[r1][c2];

        System.out.println("Enter elements of First Matrix:");
        for (i = 0; i < r1; i++) {
            for (j = 0; j < c1; j++) {
                mat1[i][j] = SC.nextInt();
            }
        }

        System.out.println("Enter elements of Second Matrix:");
        for (i = 0; i < r2; i++) {
            for (j = 0; j < c2; j++) {
                mat2[i][j] = SC.nextInt();
            }
        }

        if (r1 == r2 && c1 == c2) {
            System.out.println("Addition of Matrix:");

            for (i = 0; i < r1; i++) {
                for (j = 0; j < c1; j++) {
                    matadd[i][j] = mat1[i][j] + mat2[i][j];
                    System.out.print(" " + matadd[i][j]);
                }
                System.out.println();
            }
        } else {
            System.out.println("Addition not possible.");
        }

        if (c1 == r2) {
            System.out.println("Multiplication of Matrix:");

            for (i = 0; i < r1; i++) {
                for (j = 0; j < c2; j++) {
                    for (k = 0; k < c1; k++) {
           matmul[i][j] =matmul[i][j] + mat1[i][k] * mat2[k][j];
                    }
                    System.out.print(" " + matmul[i][j]);
                }
                System.out.println();
            }
        } else {
            System.out.println("Multiplication not possible.");
        }

        SC.close();
    }
}
