package com.zhanlin.lobaratory_work_4;

public class Matrix {

    private final int[][] elements;
    private final int rows;
    private final int columns;

    public Matrix(int[][] elements) {
        rows = elements.length;
        columns = elements[0].length;
        this.elements = new int[rows][columns];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                this.elements[i][j] = elements[i][j];
            }
        }
    }

    // Аналог операции ! из условия.
    public boolean contains(int number) {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                if (elements[i][j] == number) {
                    return true;
                }
            }
        }
        return false;
    }

    // Аналог операции - из условия.
    public Matrix subtract(Matrix other) {
        if (rows != other.rows || columns != other.columns) {
            throw new IllegalArgumentException("Размеры матриц должны совпадать");
        }

        int[][] result = new int[rows][columns];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                result[i][j] = elements[i][j] - other.elements[i][j];
            }
        }
        return new Matrix(result);
    }

    public void printMatrix() {
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(elements[i][j] + "\t");
            }
            System.out.println();
        }
    }
}
