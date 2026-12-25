package vectorshandler;

public final class Vector3 extends AbstractVector<Vector3> {
    public Vector3(double x, double y, double z) {
        super(x, y, z);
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

    public Vector3 cross(Vector3 v) {
        double i = y() * v.z() - z() * v.y();
        double j = z() * v.x() - x() * v.z();
        double k = x() * v.y() - y() * v.x();

        return new Vector3(i, j, k);
    }

    @Override
    protected Vector3 create(double[] values) {
        return new Vector3(values[0], values[1], values[2]);
    }
}
