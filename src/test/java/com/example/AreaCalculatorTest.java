package com.example;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

class AreaCalculatorTest {

    @Test
    void testCircleArea() {
        assertEquals(78.5398, AreaCalculator.circleArea(5), 0.001);
    }

    @Test
    void testRectangleArea() {
        assertEquals(24.0, AreaCalculator.rectangleArea(4, 6), 0.001);
    }

    @Test
    void testNegativeRadius() {
        assertThrows(IllegalArgumentException.class, () -> AreaCalculator.circleArea(-1));
    }
}