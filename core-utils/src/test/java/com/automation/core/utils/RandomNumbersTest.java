package com.automation.core.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class RandomNumbersTest {

    @Test
    public void generateRandomNumber() {
        var result = RandomNumbers.generateRandomNumber(1.0, 50.0);
        Assertions.assertTrue(result >= 1.0 && result <= 50.0);
    }

    @Test
    public void generateRandomNumberWithTwoDecimal() {
        var result = RandomNumbers.generateRandomNumberWithTwoDecimal(51.0, 100.0);
        System.out.println(result);
        Assertions.assertTrue(result >= 51.0 && result <= 100.0);
    }
}
