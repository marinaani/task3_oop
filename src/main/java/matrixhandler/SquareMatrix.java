package matrixhandler;

import algebra.LinearElement;
import vectorshandler.VectorSpace;

public interface SquareMatrix<M extends SquareMatrix<M, V>, V extends VectorSpace<V>>
        extends LinearElement<M> {
    M times(M other);

    V times(V vector);

    M transposed();

    double determinant();
}
