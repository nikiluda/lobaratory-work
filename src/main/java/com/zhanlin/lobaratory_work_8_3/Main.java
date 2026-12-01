package com.zhanlin.lobaratory_work_8_3;

import java.util.Scanner;

public class Main {

    private static final int ROWS = 4;
    private static final int COLS = 5;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[][] a = new int[ROWS][COLS];
        int[][] b = new int[ROWS][COLS];

        System.out.println("Введите элементы массива A (4x5):");

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                a[i][j] = scanner.nextInt();
            }
        }

        System.out.println("Введите элементы массива B (4x5):");

        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                b[i][j] = scanner.nextInt();
            }
        }

        int countA = countNegativeElements(a);
        int countB = countNegativeElements(b);

        System.out.println("\nКоличество отрицательных элементов массива A: "
                + countA);

        System.out.println("Количество отрицательных элементов массива B: "
                + countB);

        scanner.close();
    }

    public static int countNegativeElements(int[][] matrix) {

        int count = 0;

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {

                if (matrix[i][j] < 0) {
                    count++;
                }
            }
        }

        return count;
    }
}