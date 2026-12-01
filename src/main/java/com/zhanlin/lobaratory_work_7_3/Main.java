package com.zhanlin.lobaratory_work_7_3;

public class Main {

    public static void main(String[] args) {

        double a = -Math.PI;
        double b = Math.PI;
        int n = 20;

        double h = (b - a) / (n - 1);

        double[][] matrix = new double[3][n];

        for (int i = 0; i < n; i++) {

            matrix[0][i] = a + i * h;

            matrix[1][i] = 2 - Math.cos(matrix[0][i]);

            matrix[2][i] = Math.sqrt(matrix[0][i] + 4);
        }

        System.out.printf(
                "%5s %12s %12s %12s%n",
                "№", "x", "F1(x)", "F2(x)"
        );

        for (int i = 0; i < n; i++) {

            System.out.printf(
                    "%5d %12.4f %12.4f %12.4f%n",
                    i + 1,
                    matrix[0][i],
                    matrix[1][i],
                    matrix[2][i]
            );
        }
    }
}