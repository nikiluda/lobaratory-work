package com.zhanlin.lobaratory_work_9_1;

public class Main {

    private static final int SIZE = 10;

    public static void main(String[] args) {

        int[][] a = new int[SIZE][SIZE];
        int[][] b = new int[SIZE][SIZE];

        fillMatrix(a);

        fillMatrix(b);

        System.out.println("Матрица A:");

        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                System.out.printf("%4d", a[i][j]);
            }
            System.out.println();
        }

        System.out.println("\nМатрица B:");

        for (int i = 0; i < b.length; i++) {
            for (int j = 0; j < b[i].length; j++) {
                System.out.printf("%4d", b[i][j]);
            }
            System.out.println();
        }
    }

    public static void fillMatrix(int[][] matrix) {

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[i].length; j++) {

                if (i == j) {
                    matrix[i][j] = i;
                } else {
                    matrix[i][j] = 0;
                }
            }
        }
    }
}