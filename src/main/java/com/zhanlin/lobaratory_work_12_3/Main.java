package com.zhanlin.lobaratory_work_12_3;

import java.util.Random;

public class Main {

    private static final int SIZE = 5;

    public static void main(String[] args) {

        int[][] matrix = new int[SIZE][SIZE];
        Random random = new Random();


        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                matrix[i][j] = random.nextInt(5);
            }
        }
        MatrixResult resultM = calculateResult(matrix);
        MatrixResult resultM2 = multiplyMatrices(matrix, matrix);

        MatrixResult resultM3 = multiplyMatrices(
                resultM2.getMatrix(), matrix
        );

        MatrixResult resultM4 = multiplyMatrices(
                resultM3.getMatrix(), matrix
        );

        printMatrix("M", resultM);
        printMatrix("M^2", resultM2);
        printMatrix("M^3", resultM3);
        printMatrix("M^4", resultM4);
    }

    public static MatrixResult multiplyMatrices(int[][] a, int[][] b) {

        int[][] result = new int[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                for (int k = 0; k < SIZE; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return calculateResult(result);
    }

    public static MatrixResult calculateResult(int[][] matrix) {

        long sum = 0;

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                sum += matrix[i][j];
            }
        }

        double average = (double) sum / (SIZE * SIZE);

        return new MatrixResult(matrix, sum, average);
    }

    public static void printMatrix(String name, MatrixResult result) {

        System.out.println("\nМатрица " + name + ":");

        int[][] matrix = result.getMatrix();

        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf("%8d", value);
            }
            System.out.println();
        }

        System.out.println("Сумма элементов: " + result.getSum());

        System.out.printf(
                "Среднее арифметическое: %.2f%n",
                result.getAverage()
        );
    }
}