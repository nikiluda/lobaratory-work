package com.zhanlin.lobaratory_work_12_2;

import com.zhanlin.lobaratory_work_12_1.Keyword;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        List<Keyword> dictionary = new ArrayList<>();

        dictionary.add(new Keyword("int", "целое число"));
        dictionary.add(new Keyword("float", "число с плавающей точкой"));
        dictionary.add(new Keyword("double", "число двойной точности"));
        dictionary.add(new Keyword("char", "символьный тип"));
        dictionary.add(new Keyword("if", "если"));
        dictionary.add(new Keyword("else", "иначе"));
        dictionary.add(new Keyword("for", "для"));
        dictionary.add(new Keyword("while", "пока"));
        dictionary.add(new Keyword("do", "выполнить"));
        dictionary.add(new Keyword("switch", "переключатель"));
        dictionary.add(new Keyword("case", "вариант"));
        dictionary.add(new Keyword("break", "прервать"));
        dictionary.add(new Keyword("continue", "продолжить"));
        dictionary.add(new Keyword("return", "вернуть"));
        dictionary.add(new Keyword("void", "пустой тип"));
        dictionary.add(new Keyword("const", "константа"));
        dictionary.add(new Keyword("struct", "структура"));
        dictionary.add(new Keyword("class", "класс"));
        dictionary.add(new Keyword("public", "публичный"));
        dictionary.add(new Keyword("private", "закрытый"));
        dictionary.add(new Keyword("new", "создать объект"));
        dictionary.add(new Keyword("delete", "удалить объект"));

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== Словарь ключевых слов C/C++ =====");
            System.out.println("1. Подсчитать количество ключевых слов");
            System.out.println("2. Найти перевод по ключевому слову");
            System.out.println("3. Найти ключевое слово по переводу");
            System.out.println("4. Загрузить словарь из файла");
            System.out.println("5. Сохранить словарь в файл");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            String choice = scanner.nextLine();

            switch (choice) {
                case "1":
                    System.out.println("Количество ключевых слов: " + dictionary.size());
                    break;

                case "2":
                    System.out.print("Введите ключевое слово: ");

                    String word = scanner.nextLine();

                    Keyword foundWord = findByWord(dictionary, word);

                    if (foundWord != null) {
                        System.out.println(foundWord.getWord() + " -> " + foundWord.getTranslation());
                    } else {
                        System.out.println("Ключевое слово не найдено.");
                    }

                    break;

                case "3":
                    System.out.print("Введите перевод: ");

                    String translation = scanner.nextLine();

                    List<Keyword> foundTranslations =
                            findByTranslation(dictionary, translation);

                    if (!foundTranslations.isEmpty()) {

                        for (Keyword keyword : foundTranslations) {
                            System.out.println(
                                    keyword.getTranslation() + " -> " +
                                            keyword.getWord()
                            );
                        }

                    } else {
                        System.out.println("Перевод не найден.");
                    }

                    break;

                case "4":
                    System.out.print("Введите имя файла для загрузки: ");

                    String inputFile = scanner.nextLine();

                    try {
                        int count = loadFromFile(dictionary, inputFile);

                        System.out.println("Словарь успешно загружен.");
                        System.out.println("Загружено записей: " + count);

                    } catch (IOException e) {
                        System.out.println("Ошибка при загрузке файла: " + e.getMessage());
                    }

                    break;

                case "5":
                    System.out.print("Введите имя файла для сохранения: ");

                    String outputFile = scanner.nextLine();

                    try {
                        saveToFile(dictionary, outputFile);

                        System.out.println("Словарь успешно сохранён.");
                        System.out.println("Сохранено записей: " + dictionary.size());

                    } catch (IOException e) {
                        System.out.println("Ошибка при сохранении файла: " + e.getMessage());
                    }

                    break;

                case "0":
                    System.out.println("Завершение программы.");
                    return;

                default:
                    System.out.println("Некорректный выбор.");
            }


        }



    }

    public static Keyword findByWord(List<Keyword> dictionary, String word) {
        for (Keyword keyword : dictionary) {

            if (keyword.getWord().equalsIgnoreCase(word.trim())) {
                return keyword;
            }
        }
        return null;
    }

    public static List<Keyword> findByTranslation(List<Keyword> dictionary, String translation) {
        List<Keyword> result = new ArrayList<>();

        for (Keyword keyword : dictionary) {

            if (keyword.getTranslation().equalsIgnoreCase(
                    translation.trim()
            )) {
                result.add(keyword);
            }
        }

        return result;
    }

    public static int loadFromFile(
            List<Keyword> dictionary,
            String fileName
    ) throws IOException {

        List<Keyword> loadedKeywords = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(
                Path.of(fileName),
                StandardCharsets.UTF_8
        )) {

            String line;

            while ((line = reader.readLine()) != null) {

                if (line.isBlank()) {
                    continue;
                }

                String[] parts = line.split("\t", 2);

                if (parts.length != 2 ||
                        parts[0].isBlank() ||
                        parts[1].isBlank()) {

                    throw new IOException("Некорректный формат файла");
                }

                String word = parts[0].strip();
                String translation = parts[1].strip();

                loadedKeywords.add(new Keyword(word, translation));
            }
        }

        dictionary.clear();
        dictionary.addAll(loadedKeywords);

        return loadedKeywords.size();
    }

    public static void saveToFile(
            List<Keyword> dictionary,
            String fileName
    ) throws IOException {

        try (BufferedWriter writer = Files.newBufferedWriter(
                Path.of(fileName),
                StandardCharsets.UTF_8
        )) {

            for (Keyword keyword : dictionary) {

                writer.write(keyword.getWord());
                writer.write("\t");
                writer.write(keyword.getTranslation());

                writer.newLine();
            }
        }
    }
}
