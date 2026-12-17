package math.vector;

import math.exception.MathException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Vector4Test {
    @Test
    void addTest() {
        Vector4 a = new Vector4(1, 2, 3, 4);
        Vector4 b = new Vector4(5, 6, 7, 8);

        Vector4 r = a.add(b);

        assertEquals(6, r.getX(), 1e-9);
        assertEquals(8, r.getY(), 1e-9);
        assertEquals(10, r.getZ(), 1e-9);
        assertEquals(12, r.getW(), 1e-9);
    }

    @Test
    void subtractTest() {
        Vector4 a = new Vector4(5, 6, 7, 8);
        Vector4 b = new Vector4(4, 5, 6, 7);

        Vector4 r = a.subtract(b);

        assertEquals(1, r.getX(), 1e-9);
        assertEquals(1, r.getY(), 1e-9);
        assertEquals(1, r.getZ(), 1e-9);
        assertEquals(1, r.getW(), 1e-9);
    }

    @Test
    void multiplyTest() {
        Vector4 a = new Vector4(1, 2, 3, 4);
        Vector4 r = a.multiply(2);

        assertEquals(2, r.getX(), 1e-9);
        assertEquals(4, r.getY(), 1e-9);
        assertEquals(6, r.getZ(), 1e-9);
        assertEquals(8, r.getW(), 1e-9);
    }

    @Test
    void divideTest() {
        Vector4 a = new Vector4(2, 4, 6, 8);
        Vector4 r = a.divide(2);

        assertEquals(1, r.getX(), 1e-9);
        assertEquals(2, r.getY(), 1e-9);
        assertEquals(3, r.getZ(), 1e-9);
        assertEquals(4, r.getW(), 1e-9);
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(MathException.class, () -> new Vector4(1, 2, 3, 4).divide(0));
    }

    @Test
    void lengthTest() {
        Vector4 a = new Vector4(1, 1, 1, 1);

        assertEquals(2, a.length(), 1e-9);
    }

    @Test
    void normalizeTest() {
        Vector4 r = new Vector4(2, 0, 0, 0).normalize();

        assertEquals(1, r.getX(), 1e-9);
        assertEquals(0, r.getY(), 1e-9);
        assertEquals(0, r.getZ(), 1e-9);
        assertEquals(0, r.getW(), 1e-9);
        assertEquals(1, r.length(), 1e-9);
    }

    @Test
    void normalizeZeroVectorThrows() {
        assertThrows(MathException.class, () -> new Vector4(0, 0, 0, 0).normalize());
    }

    @Test
    void dotTest() {
        Vector4 a = new Vector4(1, 2, 3, 4);
        Vector4 b = new Vector4(5, 6, 7, 8);

        assertEquals(70, a.dot(b), 1e-9);
    }
}