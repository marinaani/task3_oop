package algebra;

public interface LinearElement<T extends LinearElement<T>> {
    T plus(T other);

    T minus(T other);

    T times(double lambda);

    default T negated() {
        return times(-1);
    }
}
