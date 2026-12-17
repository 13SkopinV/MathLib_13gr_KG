package math.matrix;

import math.exception.MathException;
import math.vector.Vector3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Matrix3Test {

    @Test
    void onesTest() {
        Matrix3 e = Matrix3.one();

        assertEquals(1, e.get(0, 0), 1e-9);
        assertEquals(1, e.get(1, 1), 1e-9);
        assertEquals(1, e.get(2, 2), 1e-9);
        assertEquals(0, e.get(0, 1), 1e-9);
        assertEquals(0, e.get(2, 0), 1e-9);
    }

    @Test
    void zeroTest() {
        Matrix3 z = Matrix3.zero();

        assertEquals(0, z.get(0, 0), 1e-9);
        assertEquals(0, z.get(1, 1), 1e-9);
        assertEquals(0, z.get(2, 2), 1e-9);
    }

    @Test
    void nullTableThrows() {
        assertThrows(MathException.class, () -> new Matrix3(null));
    }

    @Test
    void TableThrows() {
        assertThrows(Exception.class, () -> new Matrix3(new double[][]{{1, 2, 3}, {4, 5, 6}, {7, 9}}));
    }

    @Test
    void addTest() {
        Matrix3 a = new Matrix3(new double[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
        Matrix3 b = new Matrix3(new double[][]{{9, 8, 7}, {6, 5, 4}, {3, 2, 1}});

        Matrix3 r = a.add(b);

        assertEquals(10, r.get(0, 0), 1e-9);
        assertEquals(10, r.get(1, 1), 1e-9);
        assertEquals(10, r.get(2, 2), 1e-9);
    }

    @Test
    void subtractTest() {
        Matrix3 a = new Matrix3(new double[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
        Matrix3 b = new Matrix3(new double[][]{{9, 8, 7}, {6, 5, 4}, {3, 2, 1}});

        Matrix3 r = a.subtract(b);

        assertEquals(-8, r.get(0, 0), 1e-9);
        assertEquals(0, r.get(1, 1), 1e-9);
        assertEquals(8, r.get(2, 2), 1e-9);
    }

    @Test
    void multiplyByVectorTest() {
        Matrix3 a = new Matrix3(new double[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
        Vector3 v = new Vector3(1, 2, 3);

        Vector3 r = a.multiply(v);

        assertEquals(14, r.getX(), 1e-9);
        assertEquals(32, r.getY(), 1e-9);
        assertEquals(50, r.getZ(), 1e-9);
    }

    @Test
    void multiplyMatricesTest() {
        Matrix3 a = new Matrix3(new double[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
        Matrix3 b = new Matrix3(new double[][]{{9, 8, 7}, {6, 5, 4}, {3, 2, 1}});

        Matrix3 r = a.multiply(b);

        assertEquals(30, r.get(0, 0), 1e-9);
        assertEquals(69, r.get(1, 1), 1e-9);
        assertEquals(90, r.get(2, 2), 1e-9);
    }

    @Test
    void transposeTest() {
        Matrix3 a = new Matrix3(new double[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});

        Matrix3 t = a.transpose();

        assertEquals(1, t.get(0, 0), 1e-9);
        assertEquals(4, t.get(0, 1), 1e-9);
        assertEquals(7, t.get(0, 2), 1e-9);
        assertEquals(2, t.get(1, 0), 1e-9);
        assertEquals(6, t.get(2, 1), 1e-9);
    }

    @Test
    void determinantTest() {
        Matrix3 a = new Matrix3(new double[][]{{1, 2, 3}, {4, 5, 6}, {7, 8, 9}});
        double r = a.determinant();

        assertEquals(0, r, 1e-9);
    }
}
