package functions;

public class TabulatedFunction {
    private FunctionPoint[] points;
    private int pointsCount;

    // Конструктор 1: равномерная сетка с нулевыми значениями
    public TabulatedFunction(double leftX, double rightX, int pointsCount) {
        if (leftX >= rightX) {
            throw new IllegalArgumentException("Левая граница должна быть меньше правой");
        }
        if (pointsCount < 2) {
            throw new IllegalArgumentException("Количество точек должно быть не менее 2");
        }

        this.pointsCount = pointsCount;
        this.points = new FunctionPoint[pointsCount + 10]; // С запасом для добавления точек

        double step = (rightX - leftX) / (pointsCount - 1);
        for (int i = 0; i < pointsCount; i++) {
            double x = leftX + i * step;
            points[i] = new FunctionPoint(x, 0);
        }
    }

    // Конструктор 2: равномерная сетка с заданными значениями
    public TabulatedFunction(double leftX, double rightX, double[] values) {
        this(leftX, rightX, values.length);
        for (int i = 0; i < values.length; i++) {
            points[i].setY(values[i]);
        }
    }

    // Задание 4: Методы для работы с функцией

    // Левая граница области определения
    public double getLeftDomainBorder() {
        return points[0].getX();
    }

    // Правая граница области определения
    public double getRightDomainBorder() {
        return points[pointsCount - 1].getX();
    }

    // Значение функции в точке x
    public double getFunctionValue(double x) {
        if (x < getLeftDomainBorder() || x > getRightDomainBorder()) {
            return Double.NaN;
        }

        // Поиск интервала, содержащего x
        int i = 0;
        while (i < pointsCount - 1 && points[i + 1].getX() < x) {
            i++;
        }

        // Если точка совпадает с узлом
        if (Math.abs(points[i].getX() - x) < 1e-10) {
            return points[i].getY();
        }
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

    // Задание 5: Методы для работы с точками

    // Количество точек
    public int getPointsCount() {
        return pointsCount;
    }

    // Получение копии точки
    public FunctionPoint getPoint(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException("Индекс выходит за границы массива точек");
        }
        return new FunctionPoint(points[index]);
    }

    // Установка точки
    public void setPoint(int index, FunctionPoint point) {
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException("Индекс выходит за границы массива точек");
        }

        // Проверка порядка по X
        if ((index > 0 && point.getX() <= points[index - 1].getX()) ||
                (index < pointsCount - 1 && point.getX() >= points[index + 1].getX())) {
            throw new IllegalArgumentException("Нарушение порядка точек по X");
        }

        points[index] = new FunctionPoint(point);
    }

    // Получение X точки
    public double getPointX(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException("Индекс выходит за границы массива точек");
        }
        return points[index].getX();
    }

    // Установка X точки
    public void setPointX(int index, double x) {
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException("Индекс выходит за границы массива точек");
        }

        // Проверка порядка
        if ((index > 0 && x <= points[index - 1].getX()) ||
                (index < pointsCount - 1 && x >= points[index + 1].getX())) {
            throw new IllegalArgumentException("Нарушение порядка точек по X");
        }

        points[index].setX(x);
    }

    // Получение Y точки
    public double getPointY(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException("Индекс выходит за границы массива точек");
        }
        return points[index].getY();
    }

    // Установка Y точки
    public void setPointY(int index, double y) {
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException("Индекс выходит за границы массива точек");
        }
        points[index].setY(y);
    }

    // Задание 6: Изменение количества точек

    // Удаление точки
    public void deletePoint(int index) {
        if (index < 0 || index >= pointsCount) {
            throw new IndexOutOfBoundsException("Индекс выходит за границы массива точек");
        }
        if (pointsCount < 3) {
            throw new IllegalStateException("Нельзя удалить точку: должно остаться минимум 2 точки");
        }

        // Сдвиг массива
        System.arraycopy(points, index + 1, points, index, pointsCount - index - 1);
        pointsCount--;
        points[pointsCount] = null; // Освобождаем ссылку
    }

    // Добавление точки
    public void addPoint(FunctionPoint point) {
        // Поиск позиции для вставки
        int insertIndex = 0;
        while (insertIndex < pointsCount && points[insertIndex].getX() < point.getX()) {
            insertIndex++;
        }

        // Если точка с таким X уже существует
        if (insertIndex < pointsCount && Math.abs(points[insertIndex].getX() - point.getX()) < 1e-10) {
            points[insertIndex].setY(point.getY());
            return;
        }

        // Проверка необходимости увеличения массива
        if (pointsCount == points.length) {
            FunctionPoint[] newArray = new FunctionPoint[points.length * 2];
            System.arraycopy(points, 0, newArray, 0, pointsCount);
            points = newArray;
        }

        // Сдвиг элементов и вставка
        System.arraycopy(points, insertIndex, points, insertIndex + 1, pointsCount - insertIndex);
        points[insertIndex] = new FunctionPoint(point);
        pointsCount++;
    }

    // Вспомогательный метод для отладки (не обязательный)
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("TabulatedFunction [pointsCount=").append(pointsCount).append("]\n");
        for (int i = 0; i < pointsCount; i++) {
            sb.append(String.format("  [%d] x=%.3f, y=%.3f%n", i, points[i].getX(), points[i].getY()));
        }
        return sb.toString();
    }
}