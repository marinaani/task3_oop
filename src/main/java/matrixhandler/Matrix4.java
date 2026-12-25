package matrixhandler;

import vectorshandler.Vector4;

public final class Matrix4 extends AbstractSquareMatrix<Matrix4, Vector4> {
    private static final int SIZE = 4;

    public static final Matrix4 ZERO = new Matrix4(new double[SIZE][SIZE]);

    public static final Matrix4 IDENTITY = new Matrix4(
            1, 0, 0, 0,
            0, 1, 0, 0,
            0, 0, 1, 0,
            0, 0, 0, 1
    );

    public Matrix4(double[][] source) {
        super(source, SIZE);
    }

    public Matrix4(double a11, double a12, double a13, double a14,
                   double a21, double a22, double a23, double a24,
                   double a31, double a32, double a33, double a34,
                   double a41, double a42, double a43, double a44) {
        this(new double[][]{
                {a11, a12, a13, a14},
                {a21, a22, a23, a24},
                {a31, a32, a33, a34},
                {a41, a42, a43, a44}
        });
    }

    public Matrix3 minor(int row, int col) {
        double[][] data = new double[SIZE - 1][SIZE - 1];

        for (int i = 0, ri = 0; i < SIZE; i++) {
            if (i == row) continue;
            for (int j = 0, rj = 0; j < SIZE; j++) {
                if (j == col) continue;
                data[ri][rj] = get(i, j);
                rj++;
            }
            ri++;
        }

        return new Matrix3(data);
    }

    @Override
    public double determinant() {
        double det = 0;

        for (int j = 0; j < SIZE; j++) {
            double sign = (j % 2 == 0) ? 1 : -1;

            det += sign * get(0, j) * minor(0, j).determinant();
        }

        return det;
    }

    @Override
    protected Matrix4 create(double[][] data) {
        return new Matrix4(data);
    }

    @Override
    protected Vector4 createVector(double[] values) {
        return new Vector4(values[0], values[1], values[2], values[3]);
    }
}
