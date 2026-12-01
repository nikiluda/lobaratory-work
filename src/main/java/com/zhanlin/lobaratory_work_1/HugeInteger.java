package com.zhanlin.lobaratory_work_1;

import java.util.Arrays;

public class HugeInteger {

    private static final int MAX_DIGITS = 40;

    private final int[] digits = new int[MAX_DIGITS];
    private boolean negative;

    public HugeInteger() {
    }

    public HugeInteger(String value) {
        inputHugeInteger(value);
    }

    public void inputHugeInteger(String value) {
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Число не может быть пустым");
        }

        int firstDigit = value.charAt(0) == '-' || value.charAt(0) == '+' ? 1 : 0;
        int digitCount = value.length() - firstDigit;
        if (digitCount == 0 || digitCount > MAX_DIGITS) {
            throw new IllegalArgumentException("Число должно содержать от 1 до 40 цифр");
        }

        for (int i = firstDigit; i < value.length(); i++) {
            if (value.charAt(i) < '0' || value.charAt(i) > '9') {
                throw new IllegalArgumentException("Число должно содержать только цифры");
            }
        }

        Arrays.fill(digits, 0);
        for (int i = 0; i < digitCount; i++) {
            digits[i] = value.charAt(value.length() - 1 - i) - '0';
        }
        negative = value.charAt(0) == '-' && !isZero();
    }

    public String outputHugeInteger() {
        StringBuilder result = new StringBuilder();
        if (negative) {
            result.append('-');
        }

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
        HugeInteger result;
        if (negative == other.negative) {
            result = addMagnitudes(this, other);
            result.negative = negative && !result.isZero();
        } else {
            int comparison = compareMagnitude(other);
            if (comparison == 0) {
                return new HugeInteger();
            }
            result = comparison > 0
                    ? subtractMagnitudes(this, other)
                    : subtractMagnitudes(other, this);
            result.negative = comparison > 0 ? negative : other.negative;
        }
        return result;
    }

    public HugeInteger substractHugeIntegers(HugeInteger other) {
        HugeInteger opposite = new HugeInteger();
        System.arraycopy(other.digits, 0, opposite.digits, 0, MAX_DIGITS);
        opposite.negative = !other.negative && !other.isZero();
        return addHugeIntegers(opposite);
    }

    public HugeInteger subtractHugeIntegers(HugeInteger other) {
        return substractHugeIntegers(other);
    }

    public boolean isEqualTo(HugeInteger other) {
        return negative == other.negative && compareMagnitude(other) == 0;
    }

    public boolean isNotEqualTo(HugeInteger other) {
        return !isEqualTo(other);
    }

    public boolean isGreaterThan(HugeInteger other) {
        if (negative != other.negative) {
            return !negative;
        }
        int comparison = compareMagnitude(other);
        return negative ? comparison < 0 : comparison > 0;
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

    private int compareMagnitude(HugeInteger other) {
        for (int i = MAX_DIGITS - 1; i >= 0; i--) {
            if (digits[i] != other.digits[i]) {
                return Integer.compare(digits[i], other.digits[i]);
            }
        }
        return 0;
    }

    private static HugeInteger addMagnitudes(HugeInteger first, HugeInteger second) {
        HugeInteger result = new HugeInteger();
        int carry = 0;
        for (int i = 0; i < MAX_DIGITS; i++) {
            int sum = first.digits[i] + second.digits[i] + carry;
            result.digits[i] = sum % 10;
            carry = sum / 10;
        }
        if (carry != 0) {
            throw new ArithmeticException("Результат содержит больше 40 цифр");
        }
        return result;
    }

    private static HugeInteger subtractMagnitudes(HugeInteger first, HugeInteger second) {
        HugeInteger result = new HugeInteger();
        int borrow = 0;
        for (int i = 0; i < MAX_DIGITS; i++) {
            int difference = first.digits[i] - second.digits[i] - borrow;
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

    @Override
    public String toString() {
        return outputHugeInteger();
    }
}
