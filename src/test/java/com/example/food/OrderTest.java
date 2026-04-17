package com.example.food;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class OrderTest {

    @Test
    void testSuccess() {
        String result = "Order placed for Pizza";
        assertEquals("Order placed for Pizza", result);
    }

    @Test
    void testFailure() {
        String result = "Order failed";
        assertNotEquals("Order placed", result);
    }
}