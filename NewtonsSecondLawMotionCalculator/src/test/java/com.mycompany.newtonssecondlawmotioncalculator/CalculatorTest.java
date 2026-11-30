package com.mycompany.newtonssecondlawmotioncalculator;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


public class CalculatorTest {
    @Test
    @DisplayName("testing if juni jupiter works")
    public void testJunitJupiter() {
        System.out.println("test");
        int expected = 1;
        int actual = 1;

        Assertions.assertEquals(expected, actual);
    }
}
