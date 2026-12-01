package com.zhanlin.lobaratory_work_11_2;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.print("Введите строку: ");
        String text = scanner.nextLine().trim();

        if (text.endsWith(".")) {
            text = text.substring(0, text.length() - 1);
        }

        String[] words = text.split("\\s+");

        int count = 0;

        for (int i = 0; i < words.length; i++) {

            if (!words[i].isEmpty() && words[i].length() % 2 == 0) {
                count++;
            }
        }

        System.out.println("Количество слов с чётным числом символов: "
                + count);

        scanner.close();
    }
}