package com.zhanlin.lobaratory_work_1;

import java.util.Arrays;

public class HugeInteger {

    private static final int MAX_DIGITS = 40;

    // digits[0] — младший разряд
    // Например 123 хранится как [3, 2, 1, 0, 0, ...]
    private final int[] digits = new int[MAX_DIGITS];

    public HugeInteger() {
    }

    public HugeInteger(String value) {
        inputHugeInteger(value);
    }

    public void inputHugeInteger(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Число не может быть пустым");
        }

        if (value.length() > MAX_DIGITS) {
            throw new IllegalArgumentException(
                    "Число не может содержать больше " + MAX_DIGITS + " цифр"
            );
        }

        if (!value.matches("\\d+")) {
            throw new IllegalArgumentException(
                    "Число должно содержать только цифры"
            );
        }

        Arrays.fill(digits, 0);

        int digitIndex = 0;

        for (int i = value.length() - 1; i >= 0; i--) {
            digits[digitIndex] = value.charAt(i) - '0';
            digitIndex++;
        }
    }

    public String outputHugeInteger() {
        StringBuilder result = new StringBuilder();

        int index = MAX_DIGITS - 1;

        while (index > 0 && digits[index] == 0) {
            index--;
        }

        for (int i = index; i >= 0; i--) {
            result.append(digits[i]);
        }

        return result.toString();
    }

    public HugeInteger addHugeIntegers(HugeInteger other) {
        HugeInteger result = new HugeInteger();

        int carry = 0;

        for (int i = 0; i < MAX_DIGITS; i++) {
            int sum = this.digits[i] + other.digits[i] + carry;

            result.digits[i] = sum % 10;
            carry = sum / 10;
        }

        if (carry != 0) {
            throw new ArithmeticException(
                    "Результат содержит больше 40 цифр"
            );
        }

        return result;
    }

    public HugeInteger subtractHugeIntegers(HugeInteger other) {
        if (this.isLessThan(other)) {
            throw new ArithmeticException(
                    "Отрицательные числа пока не поддерживаются"
            );
        }

        HugeInteger result = new HugeInteger();

        int borrow = 0;

        for (int i = 0; i < MAX_DIGITS; i++) {
            int difference = this.digits[i] - other.digits[i] - borrow;

            if (difference < 0) {
                difference += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }

            result.digits[i] = difference;
        }

        return result;
    }

    public boolean isEqualTo(HugeInteger other) {
        for (int i = 0; i < MAX_DIGITS; i++) {
            if (this.digits[i] != other.digits[i]) {
                return false;
            }
        }

        return true;
    }

    public boolean isNotEqualTo(HugeInteger other) {
        return !isEqualTo(other);
    }

    public boolean isGreaterThan(HugeInteger other) {
        for (int i = MAX_DIGITS - 1; i >= 0; i--) {

            if (this.digits[i] > other.digits[i]) {
                return true;
            }

            if (this.digits[i] < other.digits[i]) {
                return false;
            }
        }

        return false;
    }

    public boolean isLessThan(HugeInteger other) {
        return other.isGreaterThan(this);
    }

    public boolean isGreaterThanOrEqualTo(HugeInteger other) {
        return isGreaterThan(other) || isEqualTo(other);
    }

    public boolean isLessThanOrEqualTo(HugeInteger other) {
        return isLessThan(other) || isEqualTo(other);
    }

    public boolean isZero() {
        for (int digit : digits) {
            if (digit != 0) {
                return false;
            }
        }

        return true;
    }

    @Override
    public String toString() {
        return outputHugeInteger();
    }
}
