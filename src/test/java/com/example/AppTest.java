package com.example;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class AppTest {
    
    @Test
    public void testAdd() {
        App calculator = new App();
        assertEquals(4, calculator.add(2, 2));
        assertEquals(10, calculator.add(5, 5));
    }

    @Test
    public void testSubtract() {
        App calculator = new App();
        assertEquals(2, calculator.subtract(5, 3));
        assertEquals(0, calculator.subtract(2, 2));
    }
}