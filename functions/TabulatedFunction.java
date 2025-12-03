package functions;

public class TabulatedFunction {
    
    private FunctionPoint[] points;
    private int pointsCount;

    public TabulatedFunction(double leftX, double rightX, int pointsCount) {
        this.pointsCount = pointsCount;
        this.points = new FunctionPoint[pointsCount + 2];

        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; i++) {
            double x = leftX + i * step;
            this.points[i] = new FunctionPoint(x, 0.0);
        }
    }

    public TabulatedFunction(double leftX, double rightX, double[] values) {
        this.pointsCount = values.length;
        this.points = new FunctionPoint[pointsCount + 2];

        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; i++) {
            double x = leftX + i * step;
            this.points[i] = new FunctionPoint(x, values[i]);
        }
    }

    public int getPointsCount() {
        return pointsCount;
    }

    public FunctionPoint getPoint(int index) {
        return new FunctionPoint(points[index]);
    }

    public double getPointX(int index) {
        return points[index].getX();
    }
    
    public double getPointY(int index) {
        return points[index].getY();
    }

    public double getLeftDomainBorder() {
        return points[0].getX();
    }
    
    public double getRightDomainBorder() {
        return points[pointsCount - 1].getX();
    }

    public double getFunctionValue(double x) {
        if (x < getLeftDomainBorder() || x > getRightDomainBorder()) {
            return Double.NaN;
        }

        if (Math.abs(x - getLeftDomainBorder()) < 1e-10) {
            return points[0].getY();
        }

        if (Math.abs(x - getRightDomainBorder()) < 1e-10) {
            return points[pointsCount - 1].getY();
        }

        for (int i = 1; i < pointsCount; i++) {
            if (x <= points[i].getX()) {
                double x1 = points[i - 1].getX();
                double y1 = points[i - 1].getY();
                double x2 = points[i].getX();
                double y2 = points[i].getY();

                return y1 + (y2 - y1) * (x - x1) / (x2 - x1);
            }
        }

        return Double.NaN;
    }

    public void setPoint(int index, FunctionPoint point) {
        boolean canSet = true;
        
        if (index > 0 && point.getX() <= points[index - 1].getX()) {
            canSet = false; 
        }
        if (index < pointsCount - 1 && point.getX() >= points[index + 1].getX()) {
            canSet = false; 
        }
        
        if (canSet) {
            points[index] = new FunctionPoint(point); 
        }
    }

    public void setPointX(int index, double x) {
        FunctionPoint temp = new FunctionPoint(points[index]);
        temp.setX(x);
       
        setPoint(index, temp);
    }

    public void setPointY(int index, double y) {
        points[index].setY(y); 
    }

    public void deletePoint(int index) {
        if (pointsCount <= 2) {
            return;
        }
        
        System.arraycopy(points, index + 1, points, index, pointsCount - index - 1);
        
        pointsCount--;
        points[pointsCount] = null; 
    }

    public void addPoint(FunctionPoint point) {
       
        if (pointsCount == points.length) {
            
            int newCapacity = points.length + points.length / 2 + 2;
            FunctionPoint[] newArray = new FunctionPoint[newCapacity];
            System.arraycopy(points, 0, newArray, 0, pointsCount);
            points = newArray;
        }
        
        
        int insertIndex = 0;
        while (insertIndex < pointsCount && points[insertIndex].getX() < point.getX()) {
            insertIndex++;
        }
        
        
        if (insertIndex < pointsCount && Math.abs(points[insertIndex].getX() - point.getX()) < 1e-10) {
            return;
        }
        
        
        if (pointsCount - insertIndex > 0) {
            System.arraycopy(points, insertIndex, points, insertIndex + 1, pointsCount - insertIndex);
        }
        
        
        points[insertIndex] = new FunctionPoint(point);
        pointsCount++;
    }
}