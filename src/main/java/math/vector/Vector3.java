package math.vector;

import math.exception.MathException;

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

    public Vector3 multiply(double k) {
        return new Vector3(x * k, y * k, z * k);
    }

    public Vector3 divide(double k) {
        if (k == 0) throw new MathException("Деление на ноль");
        return new Vector3(x / k, y / k, z / k);
    }

    public double length() {
        return Math.sqrt(x * x + y * y + z * z);
    }

    public Vector3 normalize() {
        double len = length();
        if (len == 0) throw new MathException("нулевой вектор нормализовать нельзя");
        return new Vector3(x / len, y / len, z / len);
    }

    public double dot(Vector3 v) {
        return x * v.x + y * v.y + z * v.z;
    }

    public Vector3 cross(Vector3 v) {
        return new Vector3(y * v.z - z * v.y, z * v.x - x * v.z, x * v.y - y * v.x);
    }


    public boolean equals ()  {
        return true;
    }
}
