package com.example;

import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {

    App app = new App();

    @Test
    public void testAdd() {
        assertEquals(5, app.add(2, 3));
    }

    @Test
    public void testSub() {
        assertEquals(1, app.sub(3, 2));
    }

    @Test
    public void testProduct() {
        assertEquals(6, app.product(2, 3));
    }

    @Test
    public void testDiv() {
        assertEquals(2, app.div(6, 3));
    }
}