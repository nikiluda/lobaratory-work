package com.zhanlin.lobaratory_work_2;

public class Main {

    public static void main(String[] args) {
        cyl cylinder = new cyl(5, 10);

        System.out.println("Объём цилиндра: " + cylinder.calculateVolume());
        System.out.println("Полная площадь цилиндра: " + cylinder.calculateFullArea());
    }
}
