package math.vector;

import math.exception.MathException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Vector2Test {
    @Test
    void addTest() {
        Vector2 a = new Vector2(1, 2);
        Vector2 b = new Vector2(4, 5);

        Vector2 r = a.add(b);

        assertEquals(5, r.getX(), 1e-9);
        assertEquals(7, r.getY(), 1e-9);
    }

    @Test
    void subtractTest() {
        Vector2 a = new Vector2(5, 6);
        Vector2 b = new Vector2(4, 5);

        Vector2 r = a.subtract(b);

        assertEquals(1, r.getX(), 1e-9);
        assertEquals(1, r.getY(), 1e-9);
    }

    @Test
    void multiplyTest() {
        Vector2 a = new Vector2(5, 6);
        Vector2 r = a.multiply(2);

        assertEquals(10, r.getX(), 1e-9);
        assertEquals(12, r.getY(), 1e-9);
    }

    @Test
    void divideTest() {
        Vector2 a = new Vector2(2, 8);
        Vector2 r = a.divide(2);

        assertEquals(1, r.getX(), 1e-9);
        assertEquals(4, r.getY(), 1e-9);
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(MathException.class, () -> new Vector2(1, 2).divide(0));
    }

    @Test
    void lengthTest() {
        Vector2 a = new Vector2(3, 4);

        assertEquals(5, a.length(), 1e-9);
    }

    @Test
    void normalizeTest() {
        Vector2 r = new Vector2(3, 4).normalize();

        assertEquals(0.6, r.getX(), 1e-9);
        assertEquals(0.8, r.getY(), 1e-9);
        assertEquals(1, r.length(), 1e-9);
    }

    @Test
    void normalizeZeroVectorThrows() {
        assertThrows(MathException.class, () -> new Vector2(0, 0).normalize());
    }

    @Test
    void dotTest() {
        Vector2 a = new Vector2(1, 2);
        Vector2 b = new Vector2(4, 5);

        assertEquals(14, a.dot(b), 1e-9);
    }
}