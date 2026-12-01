package com.zhanlin.lobaratory_work_6_3;

public class Main {

    public static void main(String[] args) {

        double a = -Math.PI;
        double b = Math.PI;
        int n = 20;

        // Вычисление шага
        double h = (b - a) / (n - 1);

        // Создание трёх одномерных массивов
        double[] x = new double[n];
        double[] f1 = new double[n];
        double[] f2 = new double[n];

        // Формирование массивов
        for (int i = 0; i < n; i++) {

            x[i] = a + i * h;
            f1[i] = 2 - Math.cos(x[i]);
            f2[i] = Math.sqrt(x[i] + 4);
        }

        // Вывод заголовка таблицы
        System.out.printf(
                "%5s %12s %12s %12s%n",
                "№", "x", "F1(x)", "F2(x)"
        );

        // Вывод результатов из массивов
        for (int i = 0; i < n; i++) {

            System.out.printf(
                    "%5d %12.4f %12.4f %12.4f%n",
                    i + 1, x[i], f1[i], f2[i]
            );
        }
    }
}