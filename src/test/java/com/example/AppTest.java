package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AppTest {

    @Test
    void multiply_shouldReturnProduct() {
        assertEquals(12, App.multiply(3, 4));
    }

    @Test
    void multiply_withZero_shouldReturnZero() {
        assertEquals(0, App.multiply(0, 99));
    }

    @Test
    void multiply_withNegative_shouldWork() {
        assertEquals(-15, App.multiply(-3, 5));
    }

    @Test
    void multiply_withNegative_shouldWork() {
        assertEquals(-20, App.multiply(-4,5));
    }
}

// did junit testing on multiplication app and added another negative test and comment