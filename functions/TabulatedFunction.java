package functions;

public class TabulatedFunction {
    private FunctionPoint[] points;
    private int pointsCount; // Текущее количество точек
    private static final double Epsilon = 1e-10;

    // Конструктор 1: по границам и количеству точек
    public TabulatedFunction(double leftX, double rightX, int pointsCount) {
        this.points = new FunctionPoint[pointsCount];
        this.pointsCount = pointsCount;
        double step = (rightX - leftX) / (pointsCount - 1);

        for (int i = 0; i < pointsCount; i++){
            double x = leftX + i * step;
            this.points[i] = new FunctionPoint(x, 0.0);
        }
    }

    // Конструктор 2: по границам и значениям функции
    public TabulatedFunction(double leftX, double rightX, double[] values){
        int pointsCount = values.length;
        this.points = new FunctionPoint[pointsCount];
        this.pointsCount = pointsCount;
        double step = (rightX - leftX) / (pointsCount - 1);

        for (int i = 0; i < pointsCount; i++){
            double x = leftX + i * step;
            this.points[i] = new FunctionPoint(x, values[i]);
        }
    }

    public double getLeftDomainBorder() {
        return points[0].getX();
    }

    public double getRightDomainBorder(){
        return points[points.length - 1].getX();
    }

    public double getFunctionValue(double x){
        if (x < getLeftDomainBorder() - Epsilon || x > getRightDomainBorder() + Epsilon) {
            return Double.NaN;
        }

        for (int i = 0; i < pointsCount; i++){
            if (Math.abs(points[i].getX() - x) < Epsilon) {
                return points[i].getY(); // Возвращаем соответствующий y
            }
        }

        // Поиск отрезка содержащего х
        for (int i = 0; i < points.length - 1; i++){
            double x1 = points[i].getX();
            double x2 = points[i + 1].getX();

            if (x >= x1 - Epsilon && x <= x2 + Epsilon){
                // Линейная интерполяция
                double y1 = points[i].getY();
                double y2 = points[i + 1].getY();

                return y1 + (y2 - y1) * (x - x1) / (x2 - x1);
            }
        }

        return Double.NaN;
    }

    public int getPointsCount(){
        return pointsCount;
    }

    public FunctionPoint getPoint(int index){
        return new FunctionPoint(points[index]);
    }

    public void setPoint(int index, FunctionPoint point){
        double newX = point.getX();

        if ((index != 0) && (index != points.length - 1)){
            double prevX = points[index - 1].getX();
            double nextX = points[index + 1].getX();
            if((newX > prevX + Epsilon) && (newX < nextX - Epsilon)){
                points[index] = new FunctionPoint(point);
            }
        }
        else if ((index == 0) && (newX < points[1].getX() - Epsilon)) {
            points[index] = new FunctionPoint(point);
        }
        else if ((index == points.length - 1) && (newX > points[index - 1].getX() + Epsilon)) {
            points[index] = new FunctionPoint(point);
        }
        else return;
    }

    public double getPointX(int index){
        return points[index].getX();
    }

    public void setPointX(int index, double x){
        points[index].setX(x);
    }

    public double getPointY(int index){
        return points[index].getY();
    }

    public void setPointY(int index, double y){
        points[index].setY(y);
    }

    public void deletePoint(int index){
        if (pointsCount <= 2) return;
        System.arraycopy(points, index + 1, points, index, pointsCount - index - 1);
        pointsCount--;
    }

    public void addPoint(FunctionPoint point){
        double newX = point.getX();
        for (int i = 0; i < points.length; i++) {
            if (Math.abs(points[i].getX() - newX) < Epsilon) {
                return;
            }
        }
        if (pointsCount == points.length) {
            FunctionPoint[] newPoints = new FunctionPoint[points.length * 2];
            System.arraycopy(points, 0, newPoints, 0, pointsCount);
            points = newPoints;
        }

        int insertIndex = 0;
        while (insertIndex < pointsCount && points[insertIndex].getX() < newX - Epsilon) {
            insertIndex++;
        }

        System.arraycopy(points, insertIndex, points, insertIndex + 1, pointsCount - insertIndex);

        points[insertIndex] = new FunctionPoint(point);
        pointsCount++;
    }
}