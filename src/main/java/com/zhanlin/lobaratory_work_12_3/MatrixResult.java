package com.zhanlin.lobaratory_work_12_3;

public class MatrixResult {

    private final int[][] matrix;
    private final long sum;
    private final double average;

    public MatrixResult(int[][] matrix, long sum, double average) {
        this.matrix = matrix;
        this.sum = sum;
        this.average = average;
    }

    public int[][] getMatrix() {
        return matrix;
    }

    public long getSum() {
        return sum;
    }

    public double getAverage() {
        return average;
    }
}