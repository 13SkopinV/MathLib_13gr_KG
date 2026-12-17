package math.vector;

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
}
