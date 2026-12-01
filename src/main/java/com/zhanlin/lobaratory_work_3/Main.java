package com.zhanlin.lobaratory_work_3;

public class Main {

    public static void main(String[] args) {
        Address contact = new Address("+7 900 123-45-67", "ул. Ленина, 10");

        System.out.println("Исходные данные:");
        contact.printInfo();

        contact.changePhoneNumber("+7 900 765-43-21");
        contact.changeAddress("ул. Мира, 25");

        System.out.println("\nИзменённые данные:");
        contact.printInfo();
    }
}
