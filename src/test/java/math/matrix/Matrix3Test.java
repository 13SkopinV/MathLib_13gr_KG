package math.matrix;

import math.exception.MathException;
import math.vector.Vector3;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class Matrix3Test {

    @Test
    void identityTest() {
        Matrix3 e = Matrix3.one();

        assertEquals(1, e.get(0, 0), 1e-9);
        assertEquals(1, e.get(1, 1), 1e-9);
        assertEquals(1, e.get(2, 2), 1e-9);
        assertEquals(0, e.get(0, 1), 1e-9);
        assertEquals(0, e.get(2, 0), 1e-9);
    }
}
