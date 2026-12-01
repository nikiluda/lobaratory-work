package com.zhanlin.lobaratory_work_2;

public class cyl {

    private double radius;
    private double height;

    public cyl(double radius, double height) {
        this.radius = radius;
        this.height = height;
    }

    public double calculateVolume() {
        return Math.PI * radius * radius * height;
    }

    public double calculateFullArea() {
        return 2 * Math.PI * radius * (radius + height);
    }
}
