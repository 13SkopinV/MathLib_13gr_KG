package math.vector;

import math.exception.MathException;

public class Vector4 {
    private final double x, y, z, w;

    public Vector4(double x, double y, double z, double w) {
        this.x = x;
        this.y = y;
        this.z = z;
        this.w = w;
    }

    public double getX() {
        return x;
    }

    public double getY() {
        return y;
    }

    public double getZ() {
        return z;
    }

    public double getW() {
        return w;
    }

    public Vector4 add(Vector4 other) {
        return new Vector4(x + other.x, y + other.y, z + other.z, w + other.w);
    }

    public Vector4 subtract(Vector4 other) {
        return new Vector4(x - other.x, y - other.y, z - other.z, w - other.w);
    }

    public Vector4 multiply(double k) {
        return new Vector4(x * k, y * k, z * k, w * k);
    }

    public Vector4 divide(double k) {
        if (k == 0) throw new MathException("Деление на ноль");
        return new Vector4(x / k, y / k, z / k, w / k);
    }

    public double length() {
        return Math.sqrt(x * x + y * y + z * z + w * w);
    }

    public Vector4 normalize() {
        double len = length();
        if (len == 0) throw new MathException("нулевой вектор нормализовать нельзя");
        return new Vector4(x / len, y / len, z / len, w / len);
    }

    public double dot(Vector4 other) {
        return x * other.x + y * other.y + z * other.z + w * other.w;
    }
}