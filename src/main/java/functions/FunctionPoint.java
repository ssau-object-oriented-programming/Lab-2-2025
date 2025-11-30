/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package functions;

public class FunctionPoint { // координаты x,y
    private double x;
    private double y;

    // Конструкторы
    // создаёт точку с координатами x,y
    public FunctionPoint(double x, double y) { 
        this.x = x;
        this.y = y;
    }
    // создаёт копию точки с координатами x,y
    public FunctionPoint(FunctionPoint point) {
        this.x = point.x;
        this.y = point.y;
    }
    // создаёт точку с координатами (0,0)
    public FunctionPoint() {
        this(0, 0);
    }

    // значение абсциссы
    public double getX() {
        return x;
    }
    // значение ординаты
    public double getY() {
        return y;
    }

    // изменение абсциссы
    public void setX(double x) {
        this.x = x;
    }
    // изменение ординаты
    public void setY(double y) {
        this.y = y;
    }
}
