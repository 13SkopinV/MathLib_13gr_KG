package math.vector;

public class Vector3 {
    private final double x, y, z;

    public Vector3(double x, double y, double z) {
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getY() {
        return y;
    }

    public double getX() {
        return x;
    }

    public double getZ() {
        return z;
    }

    public Vector3 add (Vector3 other) {
        return new Vector3(x + other.x, y + other.y, z + other.z);
    }

    public Vector3 subtract (Vector3 other) {
        return new Vector3(x - other.x, y - other.y, z - other.z);
    }

    public boolean equals ()  {
        return true;
    }
}
