package math.vector;

import math.exception.MathException;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Vector3Test {
    @Test
    void addTest() {
        Vector3 a = new Vector3(1, 2, 3);
        Vector3 b = new Vector3(4, 5, 6);

        Vector3 r = a.add(b);

        assertEquals(5, r.getX(), 1e-9);
        assertEquals(7, r.getY(), 1e-9);
        assertEquals(9, r.getZ(), 1e-9);
    }

    @Test
    void subtractTest() {
        Vector3 a = new Vector3(5, 6, 7);
        Vector3 b = new Vector3(4, 5, 6);

        Vector3 r = a.subtract(b);

        assertEquals(1, r.getX(), 1e-9);
        assertEquals(1, r.getY(), 1e-9);
        assertEquals(1, r.getZ(), 1e-9);
    }

    @Test
    void multiplyTest() {
        Vector3 a = new Vector3(5, 6, 7);
        Vector3 r = a.multiply(0);

        assertEquals(0, r.getX(), 1e-9);
        assertEquals(0, r.getY(), 1e-9);
        assertEquals(0, r.getZ(), 1e-9);
    }

    @Test
    void divideTest() {
        Vector3 a = new Vector3(2, 8, 10);
        Vector3 r = a.divide(2);

        assertEquals(1, r.getX(), 1e-9);
        assertEquals(4, r.getY(), 1e-9);
        assertEquals(5, r.getZ(), 1e-9);
    }

    @Test
    void divideByZeroThrows() {
        assertThrows(MathException.class, () -> new Vector3(1, 2, 3).divide(0));
    }

    @Test
    void lengthTest() {
        Vector3 a = new Vector3(3, 4 ,0);
        double b = a.length();

        assertEquals(5, b, 1e-9);
    }

    @Test
    void normalizeTest() {
        Vector3 a = new Vector3(3, 4, 0);
        Vector3 r = a.normalize();

        assertEquals(0.6, r.getX(), 1e-9);
        assertEquals(0.8, r.getY(), 1e-9);
        assertEquals(0, r.getZ(), 1e-9);
        assertEquals(1, r.length(), 1e-9);
    }

    @Test
    void normalizeZeroVectorThrows() {
        assertThrows(MathException.class, () -> new Vector3(0, 0, 0).normalize());
    }

    @Test
    void dotTest() {
        Vector3 a = new Vector3(1, 2, 3);
        Vector3 b = new Vector3(4, 5, 6);

        double r = a.dot(b);

        assertEquals(32, r, 1e-9);
    }

    @Test
    void crossOfAxesGivesZ() {
        Vector3 a = new Vector3(1, 0, 0);
        Vector3 b = new Vector3(0, 1, 0);

        Vector3 r = a.cross(b);

        assertEquals(0, r.getX(), 1e-9);
        assertEquals(0, r.getY(), 1e-9);
        assertEquals(1, r.getZ(), 1e-9);
    }
}
