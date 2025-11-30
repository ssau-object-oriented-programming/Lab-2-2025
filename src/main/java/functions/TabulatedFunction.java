/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package functions;

public class TabulatedFunction {
    private FunctionPoint[] points;
    private int pointsCount;

    // Конструкторы
    // Границы и кол-во точек
    public TabulatedFunction(double leftX, double rightX, int pointsCount) {
        if (pointsCount < 2) {
            pointsCount = 2;
        }
        if (leftX >= rightX) {
            double temp = leftX;
            leftX = rightX;
            rightX = temp;
        }

        this.pointsCount = pointsCount;
        this.points = new FunctionPoint[pointsCount + 2]; // Запас места

        // расстояние между точками
        double step = (rightX - leftX) / (pointsCount - 1); 
        for (int i = 0; i < pointsCount; i++) {
            double x = leftX + i * step;
            points[i] = new FunctionPoint(x, 0);
        }
    }
    
    // массив значений функции
    public TabulatedFunction(double leftX, double rightX, double[] values) {
        this(leftX, rightX, values.length);
        for (int i = 0; i < values.length; i++) {
            points[i].setY(values[i]);
        }
    } 

    // Методы для работы с функцией
    public double getLeftDomainBorder() { // левая граница
        return points[0].getX();
    }

    public double getRightDomainBorder() { // правая граница
        return points[pointsCount - 1].getX();
    }

    public double getFunctionValue(double x) { // значение ф-ии в точке
        // проверка левой границы
        if (x < getLeftDomainBorder() || x > getRightDomainBorder()) {
            return Double.NaN;
        }

        // Поиск интервала, в который попадает x
        int i = 0;
        while (i < pointsCount - 1 && points[i + 1].getX() < x) {
            i++;
        }

        // Если x совпадает с одной из точек
        if (Math.abs(points[i].getX() - x) < 1e-10) {
            return points[i].getY();
        }
        // проверка правой границы
        if (i < pointsCount - 1 && Math.abs(points[i + 1].getX() - x) < 1e-10) {
            return points[i + 1].getY();
        }

        // Линейная интерполяция
        double x1 = points[i].getX();
        double y1 = points[i].getY();
        double x2 = points[i + 1].getX();
        double y2 = points[i + 1].getY();

        return y1 + (y2 - y1) * (x - x1) / (x2 - x1);
    }

    // Методы для работы с точками
    
    public int getPointsCount() { // кол-во точек
        return pointsCount;
    }

    public FunctionPoint getPoint(int index) { // копия точки
        if (index < 0 || index >= pointsCount) {
            return null;
        }
        return new FunctionPoint(points[index]);
    }

    public void setPoint(int index, FunctionPoint point) { // замена точки на
        if (index < 0 || index >= pointsCount) {          // передаваемую копию
            return;
        }

        // Проверка корректности новой координаты x
        if (index > 0 && point.getX() <= points[index - 1].getX()) {
            return;
        }
        if (index < pointsCount - 1 && point.getX() >= points[index + 1].getX()) {
            return;
        }

        points[index].setX(point.getX());
        points[index].setY(point.getY());
    }

    public double getPointX(int index) { // значение абсциссы точки
        if (index < 0 || index >= pointsCount) {
            return Double.NaN;
        }
        return points[index].getX();
    }

    public void setPointX(int index, double x) { // замена абсциссы точки
        if (index < 0 || index >= pointsCount) {
            return;
        }

        // Проверка корректности новой x-координаты
        if (index > 0 && x <= points[index - 1].getX()) {
            return;
        }
        if (index < pointsCount - 1 && x >= points[index + 1].getX()) {
            return;
        }

        points[index].setX(x);
    }

    public double getPointY(int index) { // значение ординаты точки
        if (index < 0 || index >= pointsCount) {
            return Double.NaN;
        }
        return points[index].getY();
    }

    public void setPointY(int index, double y) { // замена ординаты точки
        if (index < 0 || index >= pointsCount) {
            return;
        }
        points[index].setY(y);
    }

    // Методы для изменения количества точек
    public void deletePoint(int index) { // удаление точки
        if (index < 0 || index >= pointsCount || pointsCount <= 2) {
            return;
        }

        // Сдвигаем точки влево
        for (int i = index; i < pointsCount - 1; i++) {
            points[i] = points[i + 1];
        }
        points[pointsCount - 1] = null;
        pointsCount--;
    }

    public void addPoint(FunctionPoint point) { // добавление точки
        // Если массив заполнен, увеличиваем его
        if (pointsCount >= points.length) {
            FunctionPoint[] newPoints = new FunctionPoint[points.length * 2];
            System.arraycopy(points, 0, newPoints, 0, pointsCount);
            points = newPoints;
        }

        // Находим позицию для вставки
        int insertIndex = 0;
        while (insertIndex < pointsCount && points[insertIndex].getX() < point.getX()) {
            insertIndex++;
        }

        // Сдвигаем точки вправо
        for (int i = pointsCount; i > insertIndex; i--) {
            points[i] = points[i - 1];
        }

        // Вставляем новую точку
        points[insertIndex] = new FunctionPoint(point);
        pointsCount++;
    }
}
