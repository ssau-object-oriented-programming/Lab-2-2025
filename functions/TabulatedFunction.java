package functions;

public class TabulatedFunction {
    private FunctionPoint[] points;
    private int pointsCount;

    // Конструктор с количеством точек
    public TabulatedFunction(double leftX, double rightX, int pointsCount) {
        if (leftX >= rightX || pointsCount < 2) {
            throw new IllegalArgumentException();
        }
        
        this.points = new FunctionPoint[pointsCount];
        this.pointsCount = pointsCount;
        double step = (rightX - leftX) / (pointsCount - 1);
        
        for (int i = 0; i < pointsCount; i++) {
            double x = leftX + i * step;
            points[i] = new FunctionPoint(x, 0);
        }
    }

    // Конструктор с массивом значений
    public TabulatedFunction(double leftX, double rightX, double[] values) { 
        if (leftX >= rightX || values.length < 2) {
            throw new IllegalArgumentException();
        }
        
        this.points = new FunctionPoint[values.length];
        this.pointsCount = values.length;
        double step = (rightX - leftX) / (values.length - 1);
        
        for (int i = 0; i < values.length; i++) {
            double x = leftX + i * step;
            points[i] = new FunctionPoint(x, values[i]);
        }
    }

    // Методы области определения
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

         
        for (int i = 0; i < pointsCount; i++) {
            if (Math.abs(points[i].getX() - x) < 1e-9) { 
                return points[i].getY(); 
            }
        }

        for (int i = 0; i < pointsCount - 1; i++) { 
            if (x >= points[i].getX() && x <= points[i + 1].getX()) { 
                double x1 = points[i].getX();
                double y1 = points[i].getY();
                double x2 = points[i + 1].getX();
                double y2 = points[i + 1].getY();
                
                return y1 + (y2 - y1) * (x - x1) / (x2 - x1);
            }
        }
        
        return Double.NaN;
    }

    // Методы работы с точками
    public int getPointsCount() {
        return pointsCount;
    }

    public FunctionPoint getPoint(int index) { 
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException(); 
        }
        return new FunctionPoint(points[index]); 
    }

    public void setPoint(int index, FunctionPoint point) { 
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException();
        }
        
        if (point.getX() <= points[index - 1].getX() || point.getX() >= points[index + 1].getX()) {
            throw new IllegalArgumentException(); 
        }
        
        points[index] = new FunctionPoint(point); 
    }

    public double getPointX(int index) { 
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException();
        }
        return points[index].getX(); 
    }

    public void setPointX(int index, double x) { 
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException();
        }
        
        if (x <= points[index - 1].getX() || x >= points[index + 1].getX()) { 
            throw new IllegalArgumentException();
        }
        
        points[index].setX(x); 
    }

    public double getPointY(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException();
        }
        return points[index].getY(); 
    }

    public void setPointY(int index, double y) { 
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException();
        }
        points[index].setY(y); 
    }

    // Методы изменения количества точек
    public void deletePoint(int index) { 
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException();
        }
        if (pointsCount < 3) {
            throw new IllegalStateException();
        }
        // сдвигает массив влево
        System.arraycopy(points, index + 1, points, index, pointsCount - index - 1);
        pointsCount--;                                                   
        points[pointsCount] = null;              
    }

    public void addPoint(FunctionPoint point) { 
        // Поиск позиции для вставки
        int insertIndex = 0;
        while (insertIndex < pointsCount && points[insertIndex].getX() < point.getX()) { 
            insertIndex++;
        }
        
        // Проверка на дублирование x
        if (insertIndex < pointsCount && Math.abs(points[insertIndex].getX() - point.getX()) < 1e-9) {
            throw new IllegalArgumentException();     
        }
        
        // Проверка необходимости расширения массива
        if (pointsCount == points.length) {
            FunctionPoint[] newPoints = new FunctionPoint[points.length + 10];
            System.arraycopy(points, 0, newPoints, 0, pointsCount);
            points = newPoints;
        }
        
        // Сдвиг элементов вправо и вставка
        System.arraycopy(points, insertIndex, points, insertIndex + 1, pointsCount - insertIndex);
        points[insertIndex] = new FunctionPoint(point);
        pointsCount++;
    }
}