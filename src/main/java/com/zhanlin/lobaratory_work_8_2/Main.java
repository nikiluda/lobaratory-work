package com.zhanlin.lobaratory_work_8_2;

import java.util.Scanner;

public class Main {

    private static final int SIZE = 15;

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int[] a = new int[SIZE];
        int[] b = new int[SIZE];

        System.out.println("Введите 15 целых чисел массива A:");

        for (int i = 0; i < a.length; i++) {
            a[i] = scanner.nextInt();
        }

        System.out.println("Введите 15 целых чисел массива B:");

        for (int i = 0; i < b.length; i++) {
            b[i] = scanner.nextInt();
        }

        ArrayResult resultA = processArray(a);
        ArrayResult resultB = processArray(b);

        System.out.println("\nМассив A:");
        System.out.println("Наибольшее число: "
                + resultA.getMaximum());
        System.out.println("Количество максимальных чисел: "
                + resultA.getMaximumCount());

        System.out.println("\nМассив B:");
        System.out.println("Наибольшее число: "
                + resultB.getMaximum());
        System.out.println("Количество максимальных чисел: "
                + resultB.getMaximumCount());

        scanner.close();
    }

    public static ArrayResult processArray(int[] numbers) {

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

        return new ArrayResult(maximum, maximumCount);
    }
}