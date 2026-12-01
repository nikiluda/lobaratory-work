package com.zhanlin.lobaratory_work_1;

public class Main {

    public static void main(String[] args) {

        HugeInteger first =
                new HugeInteger("99999999999999999999");

        HugeInteger second =
                new HugeInteger("12345678901234567890");

        System.out.println("Первое число: " + first);
        System.out.println("Второе число: " + second);

        HugeInteger sum = first.addHugeIntegers(second);

        System.out.println("Сумма: " + sum);

        HugeInteger difference = first.substractHugeIntegers(second);

        System.out.println("Разность: " + difference);

        System.out.println(
                "first == second: " + first.isEqualTo(second)
        );

        System.out.println(
                "first != second: " + first.isNotEqualTo(second)
        );

        System.out.println(
                "first > second: " + first.isGreaterThan(second)
        );

        System.out.println(
                "first < second: " + first.isLessThan(second)
        );

        System.out.println(
                "first >= second: " + first.isGreaterThanOrEqualTo(second)
        );

        System.out.println(
                "first <= second: " + first.isLessThanOrEqualTo(second)
        );

        System.out.println(
                "first is zero: " + first.isZero()
        );
    }
}
