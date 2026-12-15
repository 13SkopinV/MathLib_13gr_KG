package math.matrix;

import math.exception.MathException;

public class Matrix3 {
    private final double[][] data = new double[3][3];

    public Matrix3(double[][] table) {
        if (table == null) throw new MathException("Матрица пустая");
        if (table.length != 3) throw new MathException("Нужна матрица 3 на 3");
        for (int i = 0; i < 3; i++) {
            if (table[i].length != 3) throw new MathException("Нужна матрица 3 на 3");
        }
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                data[i][j] = table[i][j];
            }
        }
    }

    public Matrix3() {
    }

    public double get(int row, int col) {
        return data[row][col];
    }

    public static Matrix3 zero() {
        return new Matrix3();
    }

    public static Matrix3 one() {
        Matrix3 m = new Matrix3();
        for (int i = 0; i < 3; i++) {
            m.data[i][i] = 1;
        }
        return m;
    }

    public Matrix3 add(Matrix3 m) {
        Matrix3 result = new Matrix3();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result.data[i][j] = data[i][j] + m.data[i][j];
            }
        }
        return result;
    }

    public Matrix3 subtract(Matrix3 m) {
        Matrix3 result = new Matrix3();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result.data[i][j] = data[i][j] - m.data[i][j];
            }
        }
        return result;
    }
}
