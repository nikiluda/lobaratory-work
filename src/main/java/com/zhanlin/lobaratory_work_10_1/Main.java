package com.zhanlin.lobaratory_work_10_1;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {

    private static final int SIZE = 5;

    public static void main(String[] args) throws IOException {

        int[][] matrix = new int[SIZE][SIZE];

        Scanner scanner = new Scanner(new File("input.txt"));

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                matrix[i][j] = scanner.nextInt();
            }
        }

        scanner.close();

        int[][] matrix2 = multiplyMatrices(matrix, matrix);
        int[][] matrix3 = multiplyMatrices(matrix2, matrix);
        int[][] matrix4 = multiplyMatrices(matrix3, matrix);

        PrintWriter writer = new PrintWriter("output.txt", "UTF-8");

        printMatrix(writer, "M", matrix);
        printMatrix(writer, "M^2", matrix2);
        printMatrix(writer, "M^3", matrix3);
        printMatrix(writer, "M^4", matrix4);

        writer.close();

        System.out.println("Результаты записаны в файл output.txt");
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

    public static void printMatrix(
            PrintWriter writer, String name, int[][] matrix) {

        writer.println("\nМатрица " + name + ":");

        for (int[] row : matrix) {
            for (int value : row) {
                writer.printf("%8d", value);
            }
            writer.println();
        }

        long sum = calculateSum(matrix);
        double average = (double) sum / (SIZE * SIZE);

        writer.println("Сумма элементов: " + sum);
        writer.printf("Среднее арифметическое: %.2f%n", average);
    }
}