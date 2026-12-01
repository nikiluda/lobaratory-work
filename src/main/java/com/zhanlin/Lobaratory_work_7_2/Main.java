package com.zhanlin.Lobaratory_work_7_2;

public class Main {

    private static final int SIZE = 10;

    public static void main(String[] args) {

        int[][] matrix = new int[SIZE][SIZE];

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                matrix[i][j] = (i + 1) * (j + 1);
            }
        }

        System.out.println("Таблица Пифагора:");

        for (int i = 0; i < SIZE; i++) {
            for (int j = 0; j < SIZE; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}