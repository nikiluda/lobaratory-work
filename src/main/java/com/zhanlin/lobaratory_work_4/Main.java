package com.zhanlin.lobaratory_work_4;

public class Main {

    public static void main(String[] args) {
        Matrix first = new Matrix(new int[][]{
                {10, 8, 6},
                {4, 2, 0}
        });

        Matrix second = new Matrix(new int[][]{
                {1, 2, 3},
                {4, 5, 6}
        });

        int number = 8;
        System.out.println("Число " + number + " есть в первой матрице: "
                + first.contains(number));

        Matrix difference = first.subtract(second);
        System.out.println("Разность матриц:");
        difference.printMatrix();
    }
}
