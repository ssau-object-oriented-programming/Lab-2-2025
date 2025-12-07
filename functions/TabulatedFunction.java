package functions;

import java.awt.*;

public class TabulatedFunction {
    private FunctionPoint Points[];
    private int length;
    private double epsilon = 1e-9; //Машинный эпсилон для сравнений

    //Конструктор по количествую элементов
    public TabulatedFunction(double leftX, double rightX, int pointsCount){
        this.length = Math.max(pointsCount,2);
        this.Points =  new FunctionPoint[length];//длина должжна быть больше 2

        if (leftX - epsilon > rightX) { //Проверка на соответствие левой и правой границы
            double temp = leftX;
            leftX = rightX;
            rightX = temp;
        }

        double delta = (rightX - leftX) / (length-1); //Создание точек через равные по х промежутки
        for (int i = 0; i < pointsCount; i++){
            double x = leftX + i*delta;
            this.Points[i] = new FunctionPoint(x,0);
        }
    }
    //Конструктор по значениям
    public TabulatedFunction(double leftX, double rightX, double[] values){
        if(values == null || values.length == 0) { // Защита от null и пустого массива
            values = new double[] {0.0, 0.0};
        }

        else if(values.length < 2) { //длина должжна быть больше 2
            double[] valuesExtended = {0.0, values[0]}; //Добавляю точку (0;0) в массив
            values = valuesExtended;
        }
        this.Points =  new FunctionPoint[values.length];
        this.length = values.length;

        if (leftX - epsilon > rightX) { //Проверка на соответствие левой и правой границы
            double temp = leftX;
            leftX = rightX;
            rightX = temp;
        }

        double delta = (rightX - leftX) / (length-1);
        for (int i = 0; i < length; i++){ //Создание точек через равные по х промежутки
            double x = leftX + i*delta;
            this.Points[i] = new FunctionPoint(x, values[i]);
        }
    }

    //Геттеры
    public double getLeftDomainBorder(){
        return this.Points[0].getX();
    }
    public double getRightDomainBorder(){
        return Points[length-1].getX();
    }
    public int getPointsCount(){
        return this.length;
    }
    public FunctionPoint getPoint(int index){
        if (index < 0 || index >= length) return null;
        return new FunctionPoint(Points[index]);
    }

    public double getFunctionValue(double x){

        if ((x + epsilon < this.getLeftDomainBorder()) || (x - epsilon > this.getRightDomainBorder()))
            return Double.NaN; //x в пределах области функции

        for(int i = 0; i<length-1; i++){
            if (Points[i+1].getX() + epsilon >= x) { //Ищем нужный отрезок между точками
                FunctionPoint p1 = Points[i];
                FunctionPoint p2 = Points[i+1];

                if(Math.abs(x-p1.getX()) <= epsilon) //Если x совпадает с одной из точек-границ отрезка возвращаем соотв. y
                    return p1.getY();

                if(Math.abs(x-p2.getX()) <= epsilon)
                    return p2.getY();

                return p1.getY() + (x - p1.getX())* (p2.getY() - p1.getY()) / (p2.getX() - p1.getX()); //Считаем значение по формуле
            }
        }
        return Double.NaN;
    }

    public double getPointX(int index){
        if(index<0 || index >= length) return Double.NaN; //Проверка индекса
        return this.Points[index].getX();
    }
    public double getPointY(int index){
        if(index<0 || index >= length) return Double.NaN; //Проверка индекса
        return this.Points[index].getY();
    }

    //Сеттеры
    public void setPoint(int index, FunctionPoint point) {
        if (index < 0 || index >= length || point == null) return; //Проверка индекса
        //Проверка попадания в интерваллы
        if (index>0 && point.getX() - epsilon <= Points[index - 1].getX())
            return;
        if(( index < length -1 && point.getX() + epsilon >= Points[index + 1].getX()))
            return;

        Points[index] = new FunctionPoint(point);
    }

    public void setPointX(int index, double x){
        if (index < 0 || index >= length) return; //Проверка индексов

        //Проверка попадания в интерваллы
        if ( index > 0 && x - epsilon <= Points[index - 1].getX()) return;

        if( index < length -1 && x + epsilon >= Points[index + 1].getX()) return;

        Points[index].setX(x);
    }

    public void setPointY(int index, double y){
        if (index < 0 || index >= length) return; //Проверка индексов
        Points[index].setY(y);
    }

    public void deletePoint(int index){
        if (length <= 2 || index < 0 || index >= length) return; //Проверка индекса и длины

        for (int i = index; i < length-1; i++) //Сдвигаем элементы влево
            Points[i] = Points[i+1];
        Points[length-1] = null; //Заменяем последний на ноль
        length--; //Уменьшаем переменную длины
    }

    public void addPoint(FunctionPoint point){
        if (point == null) return;

        int index = 0; //Ищщем место для новой точки по х
        while (index < length && point.getX() - epsilon > Points[index].getX()) {
            index++;
        }
        if(Math.abs(point.getX() - Points[index].getX()) <= epsilon) { //Если совпадает с другой точкой
            return;
        }

        if (length == Points.length){ //Если массив первоначального размера, увеличиваем его
            FunctionPoint[] extendedPoints = new FunctionPoint[Points.length + 1];
            for (int i = 0; i< length; i++)
                extendedPoints[i] = Points[i];

            Points = extendedPoints;
        }

        for (int i=length; i> index; i--){ //Сдвиг элементов вправо
            Points[i] = Points[i-1];
        }
        Points[index] = new FunctionPoint(point); //Добавление элемента и увеличение переменной длины
        length++;
    }

}