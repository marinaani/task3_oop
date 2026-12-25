package vectorshandler;

public final class Vector4 extends AbstractVector<Vector4> {
    public Vector4(double x, double y, double z, double w) {
        super(x, y, z, w);
    }

    public double x() {
        return component(0);
    }

    public double y() {
        return component(1);
    }

    public double z() {
        return component(2);
    }

    public double w() {
        return component(3);
    }

    @Override
    protected Vector4 create(double[] values) {
        return new Vector4(values[0], values[1], values[2], values[3]);
    }
}
