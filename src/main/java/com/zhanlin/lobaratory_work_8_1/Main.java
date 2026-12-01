package com.zhanlin.lobaratory_work_8_1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите x1: ");
        double x1 = scanner.nextDouble();

        System.out.print("Введите x2: ");
        double x2 = scanner.nextDouble();

        System.out.print("Введите a: ");
        double a = scanner.nextDouble();

        System.out.print("Введите b: ");
        double b = scanner.nextDouble();

        double z1 = calculate(x1, a, b);
        double z2 = calculate(x2, a, b);

        System.out.printf("x1 = %.2f, z1 = %.6f%n", x1, z1);
        System.out.printf("x2 = %.2f, z2 = %.6f%n", x2, z2);

        scanner.close();
    }

    public static double calculate(double x, double a, double b) {

        double numerator = x + Math.pow(x + a, 0.25);

        double denominator = x + Math.sqrt(x - b);

        return Math.exp(-a * x) * numerator / denominator;
    }
}