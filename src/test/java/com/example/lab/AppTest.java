
package com.example.lab;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    public void testAddition() {
        assertEquals(15, 10 + 5);
    }

    @Test
    public void testSubtraction() {
        assertEquals(5, 10 - 5);
    }

    @Test
    public void testMultiplication() {
        assertEquals(50, 10 * 5);
    }

    @Test
    public void testDivision() {
        assertEquals(2, 10 / 5);
    }
}
