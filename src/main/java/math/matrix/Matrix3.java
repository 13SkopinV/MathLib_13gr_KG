package math.matrix;

import math.exception.MathException;
import math.vector.Vector3;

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

    public Vector3 multiply(Vector3 v) {
        double x = data[0][0] * v.getX() + data[0][1] * v.getY() + data[0][2] * v.getZ();
        double y = data[1][0] * v.getX() + data[1][1] * v.getY() + data[1][2] * v.getZ();
        double z = data[2][0] * v.getX() + data[2][1] * v.getY() + data[2][2] * v.getZ();
        return new Vector3(x, y, z);
    }

    public Matrix3 multiply(Matrix3 m) {
        Matrix3 result = new Matrix3();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                double sum = 0;
                for (int k = 0; k < 3; k++) {
                    sum += data[i][k] * m.data[k][j];
                }
                result.data[i][j] = sum;
            }
        }
        return result;
    }

    public Matrix3 transpose() {
        Matrix3 result = new Matrix3();
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                result.data[i][j] = data[j][i];
            }
        }
        return result;
    }

    public double determinant() {
    double plus = data[0][0] * data[1][1] * data[2][2] + data[0][1] * data[1][2] * data[2][0] + data[0][2] * data[1][0] * data[2][1];
    double minus = data[0][2] * data[1][1] * data[2][0] + data[0][0] * data[1][2] * data[2][1] + data[0][1] * data[1][0] * data[2][2];
    return plus - minus;
    }
}
