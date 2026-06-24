package com.example;

import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.After;
import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

/**
 * JUnit 4 tests — deliberately using JUnit 4 idioms a JUnit 4→5 migration
 * converts: @Before/@BeforeClass/@After annotations, org.junit.Assert static
 * imports, and @Test(expected = ...). All tests PASS, so CI is green.
 */
public class CalculatorTest {

    private Calculator calc;

    @BeforeClass
    public static void setUpClass() {
        System.out.println("starting CalculatorTest");
    }

    @Before
    public void setUp() {
        calc = new Calculator();
    }

    @After
    public void tearDown() {
        calc = null;
    }

    @Test
    public void add() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    public void subtract() {
        assertEquals(1, calc.subtract(3, 2));
    }

    @Test
    public void multiply() {
        assertEquals(6, calc.multiply(2, 3));
    }

    @Test
    public void divide() {
        assertEquals(2, calc.divide(6, 3));
        assertTrue(calc.divide(4, 2) == 2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void divideByZeroThrows() {
        calc.divide(1, 0);
    }
}
