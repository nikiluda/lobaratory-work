package com.zhanlin.lobaratory_work_6_1;

public class Main {

    private static final int[] NUMBERS = {
            12, 7, 25, 3, 25,
            18, 9, 14, 25, 6,
            21, 4, 17, 10, 2
    };

    public static void main(String[] args) {
        int maximum = NUMBERS[0];
        int maximumCount = 1;

        for (int i = 1; i < NUMBERS.length; i++) {
            if (NUMBERS[i] > maximum) {
                maximum = NUMBERS[i];
                maximumCount = 1;
            } else if (NUMBERS[i] == maximum) {
                maximumCount++;
            }
        }

        System.out.println("Наибольшее число: " + maximum);
        System.out.println("Количество максимальных чисел: " + maximumCount);
    }
}
