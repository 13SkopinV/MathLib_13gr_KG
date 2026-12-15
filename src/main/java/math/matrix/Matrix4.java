package math.matrix;

import math.exception.MathException;
import math.vector.Vector4;

public class Matrix4 {
    private final double[][] data = new double[4][4];

    public Matrix4() {
    }

    public Matrix4(double[][] table) {
        if (table == null) throw new MathException("Матрица пустая");
        if (table.length != 4) throw new MathException("Нужна матрица 4 на 4");
        for (int i = 0; i < 4; i++) {
            if (table[i].length != 4) throw new MathException("Нужна матрица 4 на 4");
        }
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                data[i][j] = table[i][j];
            }
        }
    }

    public double get(int row, int col) {
        return data[row][col];
    }

    public static Matrix4 zero() {
        return new Matrix4();
    }

    public static Matrix4 identity() {
        Matrix4 m = new Matrix4();
        for (int i = 0; i < 4; i++) {
            m.data[i][i] = 1;
        }
        return m;
    }

    public Matrix4 add(Matrix4 m) {
        Matrix4 result = new Matrix4();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result.data[i][j] = data[i][j] + m.data[i][j];
            }
        }
        return result;
    }

    public Matrix4 subtract(Matrix4 m) {
        Matrix4 result = new Matrix4();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result.data[i][j] = data[i][j] - m.data[i][j];
            }
        }
        return result;
    }

    public Vector4 multiply(Vector4 v) {
        double x = data[0][0] * v.getX() + data[0][1] * v.getY() + data[0][2] * v.getZ() + data[0][3] * v.getW();
        double y = data[1][0] * v.getX() + data[1][1] * v.getY() + data[1][2] * v.getZ() + data[1][3] * v.getW();
        double z = data[2][0] * v.getX() + data[2][1] * v.getY() + data[2][2] * v.getZ() + data[2][3] * v.getW();
        double w = data[3][0] * v.getX() + data[3][1] * v.getY() + data[3][2] * v.getZ() + data[3][3] * v.getW();
        return new Vector4(x, y, z, w);
    }

    public Matrix4 multiply(Matrix4 m) {
        Matrix4 result = new Matrix4();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                double sum = 0;
                for (int k = 0; k < 4; k++) {
                    sum += data[i][k] * m.data[k][j];
                }
                result.data[i][j] = sum;
            }
        }
        return result;
    }

    public Matrix4 transpose() {
        Matrix4 result = new Matrix4();
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                result.data[j][i] = data[i][j];
            }
        }
        return result;
    }
}