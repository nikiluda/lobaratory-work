package com.zhanlin.lobaratory_work_1;

import junit.framework.TestCase;

public class HugeIntegerTest extends TestCase {

    public void testInputOutputAndZero() {
        HugeInteger number = new HugeInteger();
        assertTrue(number.isZero());
        assertEquals("0", number.outputHugeInteger());

        number.inputHugeInteger("000123");
        assertEquals("123", number.outputHugeInteger());
        assertFalse(number.isZero());

        number.inputHugeInteger("-000123");
        assertEquals("-123", number.outputHugeInteger());
        number.inputHugeInteger("-0000");
        assertEquals("0", number.outputHugeInteger());
        assertTrue(number.isZero());

        String fortyDigits = "1234567890123456789012345678901234567890";
        number.inputHugeInteger(fortyDigits);
        assertEquals(fortyDigits, number.outputHugeInteger());
        assertEquals("-" + fortyDigits,
                new HugeInteger("-" + fortyDigits).outputHugeInteger());

        try {
            number.inputHugeInteger(fortyDigits + "1");
            fail("Число из 41 цифры должно быть отклонено");
        } catch (IllegalArgumentException expected) {
            assertEquals(fortyDigits, number.outputHugeInteger());
        }

        try {
            number.inputHugeInteger("12a3");
            fail("Нецифровой ввод должен быть отклонён");
        } catch (IllegalArgumentException expected) {
            assertEquals(fortyDigits, number.outputHugeInteger());
        }

        try {
            number.inputHugeInteger("-");
            fail("Ввод без цифр должен быть отклонён");
        } catch (IllegalArgumentException expected) {
            assertEquals(fortyDigits, number.outputHugeInteger());
        }
    }

    public void testAdditionAndOverflow() {
        HugeInteger first = new HugeInteger("999");
        HugeInteger second = new HugeInteger("1");
        assertEquals("1000", first.addHugeIntegers(second).outputHugeInteger());
        assertEquals("999", first.outputHugeInteger());
        assertEquals("1", second.outputHugeInteger());
        assertEquals("-1000", new HugeInteger("-999")
                .addHugeIntegers(new HugeInteger("-1")).outputHugeInteger());
        assertEquals("-998", new HugeInteger("-999")
                .addHugeIntegers(second).outputHugeInteger());
        assertEquals("998", first.addHugeIntegers(new HugeInteger("-1"))
                .outputHugeInteger());
        assertTrue(second.addHugeIntegers(new HugeInteger("-1")).isZero());

        HugeInteger maximum = new HugeInteger("9999999999999999999999999999999999999999");
        try {
            maximum.addHugeIntegers(second);
            fail("Сумма из 41 цифры должна вызвать переполнение");
        } catch (ArithmeticException expected) {
            assertEquals("9999999999999999999999999999999999999999", maximum.outputHugeInteger());
        }
        try {
            new HugeInteger("-9999999999999999999999999999999999999999")
                    .addHugeIntegers(new HugeInteger("-1"));
            fail("Отрицательная сумма из 41 цифры должна вызвать переполнение");
        } catch (ArithmeticException expected) {
            // Ожидаемое переполнение.
        }
    }

    public void testSubtractionAndBorrow() {
        HugeInteger first = new HugeInteger("1000");
        HugeInteger second = new HugeInteger("1");
        assertEquals("999", first.substractHugeIntegers(second).outputHugeInteger());
        assertEquals("999", first.subtractHugeIntegers(second).outputHugeInteger());
        assertTrue(first.substractHugeIntegers(first).isZero());

        assertEquals("-999", second.substractHugeIntegers(first).outputHugeInteger());
        assertEquals("1001", first.substractHugeIntegers(new HugeInteger("-1"))
                .outputHugeInteger());
        assertEquals("-999", new HugeInteger("-1000")
                .substractHugeIntegers(new HugeInteger("-1")).outputHugeInteger());
        assertEquals("1", second.outputHugeInteger());

        try {
            new HugeInteger("-9999999999999999999999999999999999999999")
                    .substractHugeIntegers(second);
            fail("Разность из 41 цифры должна вызвать переполнение");
        } catch (ArithmeticException expected) {
            // Ожидаемое переполнение.
        }
    }

    public void testComparisons() {
        HugeInteger twelve = new HugeInteger("00012");
        HugeInteger equal = new HugeInteger("12");
        HugeInteger thirteen = new HugeInteger("13");

        assertTrue(twelve.isEqualTo(equal));
        assertFalse(twelve.isNotEqualTo(equal));
        assertTrue(twelve.isGreaterThanOrEqualTo(equal));
        assertTrue(twelve.isLessThanOrEqualTo(equal));
        assertFalse(twelve.isGreaterThan(equal));
        assertFalse(twelve.isLessThan(equal));

        assertTrue(twelve.isNotEqualTo(thirteen));
        assertTrue(twelve.isLessThan(thirteen));
        assertTrue(thirteen.isGreaterThan(twelve));
        assertFalse(thirteen.isLessThanOrEqualTo(twelve));
        assertFalse(twelve.isGreaterThanOrEqualTo(thirteen));

        HugeInteger negativeTwelve = new HugeInteger("-12");
        HugeInteger negativeThirteen = new HugeInteger("-13");
        assertTrue(negativeTwelve.isGreaterThan(negativeThirteen));
        assertTrue(negativeThirteen.isLessThan(negativeTwelve));
        assertTrue(twelve.isGreaterThan(negativeTwelve));
        assertTrue(negativeTwelve.isLessThan(twelve));
        assertFalse(negativeTwelve.isEqualTo(twelve));
    }
}
