package vectorshandler;

import algebra.LinearElement;

public interface VectorSpace<T extends VectorSpace<T>> extends LinearElement<T> {
    double DEFAULT_EPS = 1e-9;

    double dot(T other);

    boolean approxEquals(T other, double eps);

    default boolean approxEquals(T other) {
        return approxEquals(other, DEFAULT_EPS);
    }

    double length();

    double[] toArray();

    default T dividedBy(double lambda) {
        if (lambda == 0) throw new ArithmeticException("Division by zero");
        return times(1.0 / lambda);
    }

    default T normalized() {
        double len = length();
        if (len == 0) throw new ArithmeticException("Cannot normalize zero vector");
        return dividedBy(len);
    }
}
