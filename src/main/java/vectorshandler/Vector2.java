package vectorshandler;

public final class Vector2 extends AbstractVector<Vector2> {
    public Vector2(double x, double y) {
        super(x, y);
    }

    public double x() {
        return component(0);
    }

    public double y() {
        return component(1);
    }

    @Override
    protected Vector2 create(double[] values) {
        return new Vector2(values[0], values[1]);
    }
}
