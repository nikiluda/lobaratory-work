package com.zhanlin.lobaratory_work_11_1;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите последовательность символов: ");
        String sequence = scanner.nextLine();

        if (sequence.isEmpty()) {
            System.out.println("Последовательность пуста.");
            scanner.close();
            return;
        }

        char minimum = sequence.charAt(0);

        for (int i = 1; i < sequence.length(); i++) {

            if (sequence.charAt(i) < minimum) {
                minimum = sequence.charAt(i);
            }
        }

        System.out.println("Первый символ по алфавиту: " + minimum);

        scanner.close();
    }
}