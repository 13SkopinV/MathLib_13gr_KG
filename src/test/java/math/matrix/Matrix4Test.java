package math.matrix;

import math.exception.MathException;
import math.vector.Vector4;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Matrix4Test {
    @Test
    void onesTest() {
        Matrix4 e = Matrix4.identity();

        assertEquals(1, e.get(0, 0), 1e-9);
        assertEquals(1, e.get(1, 1), 1e-9);
        assertEquals(1, e.get(2, 2), 1e-9);
        assertEquals(1, e.get(3, 3), 1e-9);
        assertEquals(0, e.get(0, 1), 1e-9);
        assertEquals(0, e.get(3, 0), 1e-9);
    }

    @Test
    void zeroTest() {
        Matrix4 z = Matrix4.zero();

        assertEquals(0, z.get(0, 0), 1e-9);
        assertEquals(0, z.get(2, 2), 1e-9);
        assertEquals(0, z.get(3, 3), 1e-9);
    }

    @Test
    void nullTableThrows() {
        assertThrows(MathException.class, () -> new Matrix4(null));
    }

    @Test
    void TableThrows() {
        assertThrows(Exception.class, () -> new Matrix4(new double[][]{{1, 2, 3}, {4, 5, 6}, {7, 9}}));
    }

    @Test
    void addTest() {
        Matrix4 a = new Matrix4(new double[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}});
        Matrix4 b = new Matrix4(new double[][]{{16, 15, 14, 13}, {12, 11, 10, 9}, {8, 7, 6, 5}, {4, 3, 2, 1}});

        Matrix4 r = a.add(b);

        assertEquals(17, r.get(0, 0), 1e-9);
        assertEquals(17, r.get(1, 1), 1e-9);
        assertEquals(17, r.get(3, 3), 1e-9);
    }

    @Test
    void subtractTest() {
        Matrix4 a = new Matrix4(new double[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}});
        Matrix4 b = new Matrix4(new double[][]{{16, 15, 14, 13}, {12, 11, 10, 9}, {8, 7, 6, 5}, {4, 3, 2, 1}});

        Matrix4 r = a.subtract(b);

        assertEquals(-15, r.get(0, 0), 1e-9);
        assertEquals(-5, r.get(1, 1), 1e-9);
        assertEquals(5, r.get(2, 2), 1e-9);
        assertEquals(15, r.get(3, 3), 1e-9);
    }

    @Test
    void multiplyByVectorTest() {
        Matrix4 a = new Matrix4(new double[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}});
        Vector4 v = new Vector4(1, 2, 3, 4);

        Vector4 r = a.multiply(v);

        assertEquals(30, r.getX(), 1e-9);
        assertEquals(70, r.getY(), 1e-9);
        assertEquals(110, r.getZ(), 1e-9);
        assertEquals(150, r.getW(), 1e-9);
    }

    @Test
    void multiplyMatricesTest() {
        Matrix4 a = new Matrix4(new double[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}});
        Matrix4 b = new Matrix4(new double[][]{{16, 15, 14, 13}, {12, 11, 10, 9}, {8, 7, 6, 5}, {4, 3, 2, 1}});

        Matrix4 r = a.multiply(b);

        assertEquals(80, r.get(0, 0), 1e-9);
        assertEquals(214, r.get(1, 1), 1e-9);
        assertEquals(386, r.get(3, 3), 1e-9);
    }

    @Test
    void transposeTest() {
        Matrix4 a = new Matrix4(new double[][]{{1, 2, 3, 4}, {5, 6, 7, 8}, {9, 10, 11, 12}, {13, 14, 15, 16}});

        Matrix4 t = a.transpose();

        assertEquals(1, t.get(0, 0), 1e-9);
        assertEquals(5, t.get(0, 1), 1e-9);
        assertEquals(13, t.get(0, 3), 1e-9);
        assertEquals(2, t.get(1, 0), 1e-9);
        assertEquals(12, t.get(3, 2), 1e-9);
    }
}
