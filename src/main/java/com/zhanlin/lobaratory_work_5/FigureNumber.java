package com.zhanlin.lobaratory_work_5;

public class FigureNumber {

    private final int number;

    public FigureNumber(int number) {
        this.number = number;
    }

    public void printFigureName() {
        switch (number) {
            case 1:
                System.out.println("Круг");
                break;
            case 2:
                System.out.println("Квадрат");
                break;
            case 3:
                System.out.println("Прямоугольник");
                break;
            case 4:
                System.out.println("Треугольник");
                break;
            default:
                System.out.println("Фигура с таким номером неизвестна");
        }
    }
}
