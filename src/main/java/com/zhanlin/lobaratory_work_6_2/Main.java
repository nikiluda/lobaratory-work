package com.zhanlin.lobaratory_work_6_2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int[] numbers = new int[15];

        System.out.println("Введите 15 целых чисел:");
        for (int i = 0; i < numbers.length; i++) {
            numbers[i] = scanner.nextInt();
        }

        int maximum = numbers[0];
        int maximumCount = 1;

        for (int i = 1; i < numbers.length; i++) {
            if (numbers[i] > maximum) {
                maximum = numbers[i];
                maximumCount = 1;
            } else if (numbers[i] == maximum) {
                maximumCount++;
            }
        }

        System.out.println("Наибольшее число: " + maximum);
        System.out.println("Количество максимальных чисел: " + maximumCount);
    }
}
