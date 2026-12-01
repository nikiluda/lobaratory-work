package com.zhanlin.lobaratory_work_10_2;

import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) throws IOException {

        Scanner scanner1 = new Scanner(new File("F1.txt"));
        Scanner scanner2 = new Scanner(new File("F2.txt"));

        PrintWriter writer = new PrintWriter("F.txt", "UTF-8");

        while (scanner1.hasNext()) {
            int number = scanner1.nextInt();
            writer.print(number + " ");
        }

        while (scanner2.hasNext()) {
            int number = scanner2.nextInt();
            writer.print(number + " ");
        }

        scanner1.close();
        scanner2.close();
        writer.close();

        System.out.println("Файлы успешно объединены.");
        System.out.println("Результат записан в файл F.txt");
    }
}