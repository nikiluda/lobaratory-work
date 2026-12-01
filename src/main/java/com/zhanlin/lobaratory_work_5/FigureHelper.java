package com.zhanlin.lobaratory_work_5;

public class FigureHelper {

    // Аналог дружественной функции из C++.
    public static String determineFigures(int parameterCount) {
        switch (parameterCount) {
            case 1:
                return "Круг или квадрат";
            case 2:
                return "Прямоугольник";
            case 3:
                return "Треугольник";
            default:
                return "Известных фигур нет";
        }
    }
}
