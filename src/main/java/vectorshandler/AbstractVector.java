package vectorshandler;

import java.util.Arrays;
import java.util.StringJoiner;
import java.util.function.DoubleBinaryOperator;
import java.util.function.DoubleUnaryOperator;

public abstract class AbstractVector<T extends AbstractVector<T>> implements VectorSpace<T> {
    private final double[] components;

    protected AbstractVector(double... values) {
        components = Arrays.stream(values).map(value -> value + 0.0).toArray();
    }

    protected abstract T create(double[] values);

    protected final double component(int index) {
        return components[index];
    }

    @Override
    public final double[] toArray() {
        return components.clone();
    }

    @Override
    public final T plus(T other) {
        return combine(other, Double::sum);
    }

    @Override
    public final T minus(T other) {
        return combine(other, (a, b) -> a - b);
    }

    @Override
    public final T times(double lambda) {
        return map(value -> value * lambda);
    }

    @Override
    public final double dot(T other) {
        double sum = components[0] * other.component(0);
        for (int i = 1; i < components.length; i++) {
            sum += components[i] * other.component(i);
        }
        return sum;
    }

    @Override
    public final double length() {
        double sum = 0;
        for (double value : components) {
            sum += value * value;
        }
        return Math.sqrt(sum);
    }

    @Override
    public final boolean approxEquals(T other, double eps) {
        for (int i = 0; i < components.length; i++) {
            if (!(Math.abs(components[i] - other.component(i)) <= eps)) {
                return false;
            }
        }
        return true;
    }

    @Override
    public final boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        return Arrays.equals(components, ((AbstractVector<?>) o).components);
    }

    @Override
    public final int hashCode() {
        return Arrays.hashCode(components);
    }

    @Override
    public final String toString() {
        StringJoiner joiner = new StringJoiner(", ", "(", ")");
        for (double value : components) {
            joiner.add(String.valueOf(value));
        }
        return joiner.toString();
    }

    private T map(DoubleUnaryOperator operator) {
        return create(Arrays.stream(components).map(operator).toArray());
    }

    private T combine(T other, DoubleBinaryOperator operator) {
        double[] result = new double[components.length];
        for (int i = 0; i < components.length; i++) {
            result[i] = operator.applyAsDouble(components[i], other.component(i));
        }
        return create(result);
    }
}
