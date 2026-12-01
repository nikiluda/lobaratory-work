package com.zhanlin.lobaratory_work_9_2;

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

        int[][] matrix2 = multiplyMatrices(matrix, matrix);
        int[][] matrix3 = multiplyMatrices(matrix2, matrix);
        int[][] matrix4 = multiplyMatrices(matrix3, matrix);

        //Вывод результатов
        printMatrix("M", matrix);
        printMatrix("M^2", matrix2);
        printMatrix("M^3", matrix3);
        printMatrix("M^4", matrix4);
    }

    public static int[][] multiplyMatrices(int[][] a, int[][] b) {

        int[][] result = new int[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                for (int k = 0; k < SIZE; k++) {
                    result[i][j] += a[i][k] * b[k][j];
                }
            }
        }

        return result;
    }

    public static long calculateSum(int[][] matrix) {

        long sum = 0;

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                sum += matrix[i][j];
            }
        }

        return sum;
    }

    public static void printMatrix(String name, int[][] matrix) {

        System.out.println("\nМатрица " + name + ":");

        for (int[] row : matrix) {
            for (int value : row) {
                System.out.printf("%8d", value);
            }
            System.out.println();
        }

        long sum = calculateSum(matrix);
        double average = (double) sum / (SIZE * SIZE);

        System.out.println("Сумма элементов: " + sum);
        System.out.printf("Среднее арифметическое: %.2f%n", average);
    }
}
