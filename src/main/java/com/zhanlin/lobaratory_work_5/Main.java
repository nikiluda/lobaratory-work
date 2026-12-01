package com.zhanlin.lobaratory_work_5;

public class Main {

    public static void main(String[] args) {
        FigureNumber figure = new FigureNumber(3);

        System.out.print("Фигура под номером 3: ");
        figure.printFigureName();

        int parameterCount = 2;
        System.out.println("Фигуры по количеству параметров ("
                + parameterCount + "): "
                + FigureHelper.determineFigures(parameterCount));
    }
}
