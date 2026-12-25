package matrixhandler;

import vectorshandler.VectorSpace;

import java.util.Arrays;
import java.util.Objects;

public abstract class AbstractSquareMatrix<M extends AbstractSquareMatrix<M, V>, V extends VectorSpace<V>>
        implements SquareMatrix<M, V> {
    private final double[][] m;

    protected AbstractSquareMatrix(double[][] source, int size) {
        this.m = validatedCopy(source, size);
    }

    protected abstract M create(double[][] data);

    protected abstract V createVector(double[] values);

    public final double[] get(int i) {
        return m[i].clone();
    }

    public final double get(int i, int j) {
        return m[i][j];
    }

    @Override
    public final M plus(M other) {
        requireMatrix(other);
        return generate((i, j) -> get(i, j) + other.get(i, j));
    }

    @Override
    public final M minus(M other) {
        requireMatrix(other);
        return generate((i, j) -> get(i, j) - other.get(i, j));
    }

    @Override
    public final M times(double lambda) {
        return generate((i, j) -> get(i, j) * lambda);
    }

    @Override
    public final M times(M other) {
        requireMatrix(other);
        return generate((i, j) -> {
            double sum = get(i, 0) * other.get(0, j);
            for (int k = 1; k < size(); k++) {
                sum += get(i, k) * other.get(k, j);
            }
            return sum;
        });
    }

    @Override
    public final V times(V vector) {
        Objects.requireNonNull(vector, "Vector cannot be null");

        double[] source = vector.toArray();
        double[] result = new double[size()];

        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                result[i] += get(i, j) * source[j];
            }
        }

        return createVector(result);
    }

    @Override
    public final M transposed() {
        return generate((i, j) -> get(j, i));
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return Arrays.deepEquals(m, ((AbstractSquareMatrix<?, ?>) o).m);
    }

    @Override
    public final int hashCode() {
        return Arrays.deepHashCode(m);
    }

    @Override
    public final String toString() {
        StringBuilder builder = new StringBuilder();
        for (double[] row : m) {
            builder.append(Arrays.toString(row)).append('\n');
        }
        return builder.toString();
    }

    private int size() {
        return m.length;
    }

    private M generate(Element element) {
        double[][] data = new double[size()][size()];
        for (int i = 0; i < size(); i++) {
            for (int j = 0; j < size(); j++) {
                data[i][j] = element.at(i, j);
            }
        }
        return create(data);
    }

    private static void requireMatrix(Object matrix) {
        Objects.requireNonNull(matrix, "Matrix cannot be null");
    }

    private static double[][] validatedCopy(double[][] source, int size) {
        Objects.requireNonNull(source, "Matrix data cannot be null");
        requireSize(source.length, size);

        double[][] copy = new double[size][];

        for (int i = 0; i < size; i++) {
            Objects.requireNonNull(source[i], "Matrix row cannot be null");
            requireSize(source[i].length, size);
            copy[i] = source[i].clone();
        }

        return copy;
    }

    private static void requireSize(int actual, int expected) {
        if (actual != expected) {
            throw new IllegalArgumentException("Matrix must be " + expected + "x" + expected);
        }
    }

    @FunctionalInterface
    private interface Element {
        double at(int row, int column);
    }
}
