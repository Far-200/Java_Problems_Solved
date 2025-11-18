package Day3.Arrays;

//Important problem on 2D arrays and for placements

import java.util.*;

//To print a 2D array in spiral form
public class Spiral {
    int[][] matrix;
    int rows, cols;

    Spiral(int r, int c) {
        rows = r;
        cols = c;
        matrix = new int[rows][cols];
    }

    void readMatrix() {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the elements of the matrix:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                matrix[i][j] = sc.nextInt();
            }
        }
        sc.close();
    }

    void printSpiral() {
        int top = 0, bottom = rows - 1;
        int left = 0, right = cols - 1;

        System.out.println("Spiral order of the matrix:");
        while (top <= bottom && left <= right) {
            for (int i = left; i <= right; i++) {
                System.out.print(matrix[top][i] + " ");
            }
            top++;

            for (int i = top; i <= bottom; i++) {
                System.out.print(matrix[i][right] + " ");
            }
            right--;

            if (top <= bottom) {
                for (int i = right; i >= left; i--) {
                    System.out.print(matrix[bottom][i] + " ");
                }
                bottom--;
            }

            if (left <= right) {
                for (int i = bottom; i >= top; i--) {
                    System.out.print(matrix[i][left] + " ");
                }
                left++;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter number of rows:");
        int r = sc.nextInt();
        System.out.println("Enter number of columns:");
        int c = sc.nextInt();

        Spiral spiralMatrix = new Spiral(r, c);
        spiralMatrix.readMatrix();
        spiralMatrix.printSpiral();

        // Printing the original matrix for reference
        System.out.println("\nOriginal Matrix:");
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                System.out.print(spiralMatrix.matrix[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }

}
