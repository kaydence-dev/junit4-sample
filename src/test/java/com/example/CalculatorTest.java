package com.example;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * JUnit 4 tests — deliberately using JUnit 4 idioms a JUnit 4→5 migration
 * converts: @Before/@BeforeClass/@After annotations, org.junit.Assert static
 * imports, and @Test(expected = ...). All tests PASS, so CI is green.
 */
class CalculatorTest {

    private Calculator calc;

    @BeforeAll
    protected static void setUpClass() {
        System.out.println("starting CalculatorTest");
    }

    @BeforeEach
    protected void setUp() {
        calc = new Calculator();
    }

    @AfterEach
    protected void tearDown() {
        calc = null;
    }

    @Test
    protected void add() {
        assertEquals(5, calc.add(2, 3));
    }

    @Test
    protected void subtract() {
        assertEquals(1, calc.subtract(3, 2));
    }

    @Test
    protected void multiply() {
        assertEquals(6, calc.multiply(2, 3));
    }

    @Test
    protected void divide() {
        assertEquals(2, calc.divide(6, 3));
        assertTrue(calc.divide(4, 2) == 2);
    }

    @Test
    protected void divideByZeroThrows() {
        assertThrows(IllegalArgumentException.class, () -> calc.divide(1, 0));
    }
}
