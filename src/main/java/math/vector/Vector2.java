package math.vector;

import math.exception.MathException;

public class Vector2 {
    private final double x, y;

    public Vector2(double x, double y) {
        this.x = x;
        this.y = y;
    }

    public double getY() {
        return y;
    }

    public double getX() {
        return x;
    }

    public Vector2 add (Vector2 other) {
        return new Vector2(x + other.x, y + other.y);
    }

    public Vector2 subtract (Vector2 other) {
        return new Vector2(x - other.x, y - other.y);
    }

    public Vector2 multiply(double k) {
        return new Vector2(x * k, y * k);
    }

    public Vector2 divide(double k) {
        if (k == 0) throw new MathException("Деление на ноль");
        return new Vector2(x / k, y / k);
    }

    public double length() {
        return Math.sqrt(x * x + y * y);
    }

    public Vector2 normalize() {
        double len = length();
        if (len == 0) throw new MathException("нулевой вектор нормализовать нельзя");
        return new Vector2(x / len, y / len);
    }

    public double dot(Vector2 v) {
        return x * v.x + y * v.y;
    }
}
