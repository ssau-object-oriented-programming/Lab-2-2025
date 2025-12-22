package functions;

public class TabulatedFunction {
    private FunctionPoint[] points;
    private int size;

    public TabulatedFunction(double leftX, double rightX, int pointsCount) {
        if (pointsCount < 2) {
            throw new IllegalArgumentException("pointsCount должно быть >= 2");
        }
        this.points = new FunctionPoint[pointsCount];
        this.size = pointsCount;
        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; i++) {
            double x = leftX + i * step;
            this.points[i] = new FunctionPoint(x, 0.0);
        }
    }

    public TabulatedFunction(double leftX, double rightX, double[] values) {
        if (values == null || values.length < 2) {
            throw new IllegalArgumentException("values должно быть >= 2");
        }
        int n = values.length;
        this.points = new FunctionPoint[n];
        this.size = n;
        double step = (rightX - leftX) / (n - 1);
        for (int i = 0; i < n; i++) {
            double x = leftX + i * step;
            this.points[i] = new FunctionPoint(x, values[i]);
        }
    }

    public double getLeftDomainBorder() {
        return points[0].getX();
    }

    public double getRightDomainBorder() {
        return points[size - 1].getX();
    }

    public double getFunctionValue(double x) {
        double left = getLeftDomainBorder();
        double right = getRightDomainBorder();
        if (x < left || x > right) {
            return Double.NaN;
        }

        for (int i = 0; i < size; i++) {
            if (Double.compare(points[i].getX(), x) == 0) {
                return points[i].getY();
            }
        }
        for (int i = 0; i < size - 1; i++) {
            double x0 = points[i].getX();
            double x1 = points[i + 1].getX();
            if (x >= x0 && x <= x1) {
                double y0 = points[i].getY();
                double y1 = points[i + 1].getY();
                return y0 + (y1 - y0) * (x - x0) / (x1 - x0);
            }
        }
        return Double.NaN;
    }

    public int getPointsCount() {
        return size;
    }

    public FunctionPoint getPoint(int index) {
        checkIndex(index);
        return new FunctionPoint(points[index]);
    }

    public void setPoint(int index, FunctionPoint point) {
        checkIndex(index);
        double left, right;
        if (index == 0) {
            left = Double.NEGATIVE_INFINITY;
        } else {
            left = points[index - 1].getX();
        }
        if (index == size - 1) {
            right = Double.POSITIVE_INFINITY;
        } else {
            right = points[index + 1].getX();
        }
        if (point.getX() <= left || point.getX() >= right) {
            return;
        }
        points[index] = new FunctionPoint(point);
    }

    public double getPointX(int index) {
        checkIndex(index);
        return points[index].getX();
    }

    public void setPointX(int index, double x) {
        checkIndex(index);
        double left, right;
        if (index == 0) {
            left = Double.NEGATIVE_INFINITY;
        } else {
            left = points[index - 1].getX();
        }
        if (index == size - 1) {
            right = Double.POSITIVE_INFINITY;
        } else {
            right = points[index + 1].getX();
            if (x <= left || x >= right) {
                return;
            }
            points[index].setX(x);
        }
    }

    public double getPointY(int index) {
        checkIndex(index);
        return points[index].getY();
    }

    public void setPointY(int index, double y) {
        checkIndex(index);
        points[index].setY(y);
    }

    public void deletePoint(int index) {
        if (size <= 2) {
            throw new IllegalStateException("Невозможно удалить точку должно быть минимум 2 точки");
        }
        checkIndex(index);
        int numMoved = size - index - 1;
        if (numMoved > 0) {
            System.arraycopy(points, index + 1, points, index, numMoved);
        }
        points[size - 1] = null;
        size--;
    }

    public void addPoint(FunctionPoint point) {
        int pos = 0;
        while (pos < size && points[pos].getX() < point.getX()) {
            pos++;
        }

        if (size >= points.length) {
            int newCapacity = points.length * 2;
            FunctionPoint[] newArr = new FunctionPoint[newCapacity];
            System.arraycopy(points, 0, newArr, 0, size);
            points = newArr;
        }

        if (size - pos > 0) {
            System.arraycopy(points, pos, points, pos + 1, size - pos);
        }
        points[pos] = new FunctionPoint(point);
        size++;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index out of range: " + index);
        }
    }
}
