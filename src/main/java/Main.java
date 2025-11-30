/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import functions.*;

public class Main {
    public static void main(String[] args) {
        // Создаем табулированную функцию для f(x) = x^2
        System.out.println("Создаем функцию f(x) = x^2 на интервале [0, 4] с 5 точками:");
        TabulatedFunction function = new TabulatedFunction(0, 4, 5);
        
        // Задаем значения y = x^2
        for (int i = 0; i < function.getPointsCount(); i++) {
            double x = function.getPointX(i);
            function.setPointY(i, x * x);
        } 
        
        
        printFunctionPoints(function);// Выводим точки функции
        
        // Тестируем вычисление значений в различных точках
        System.out.println("\nВычисление значений функции в различных точках:");
        double[] testPoints = {-1, 0, 0.5, 1, 1.5, 2, 3, 4, 5};
        for (double x : testPoints) {
            double y = function.getFunctionValue(x);
            System.out.printf("f(%.1f) = %.3f%n", x, y);
        } 
        
        // Тестируем изменение точек
        System.out.println("\nИзменяем точку с индексом 2 на (1.5, 2.25):");
        function.setPoint(2, new FunctionPoint(1.5, 2.25));
        printFunctionPoints(function);
        
        // Тестируем добавление точки
        System.out.println("\nДобавляем точку (2.5, 6.25):");
        function.addPoint(new FunctionPoint(2.5, 6.25));
        printFunctionPoints(function);
        
        // Тестируем удаление точки
        System.out.println("\nУдаляем точку с индексом 1:");
        function.deletePoint(1);
        printFunctionPoints(function);
        
        // Проверяем значения после изменений
        System.out.println("\nПроверяем значения после изменений:");
        for (double x : new double[]{0.5, 1.5, 2.5, 3.5}) {
            double y = function.getFunctionValue(x);
            System.out.printf("f(%.1f) = %.3f%n", x, y);
        }
    }
    
    private static void printFunctionPoints(TabulatedFunction function) {
        System.out.println("Точки функции:");
        for (int i = 0; i < function.getPointsCount(); i++) {
            System.out.printf("  [%d] (%.2f; %.2f)%n", 
                i, function.getPointX(i), function.getPointY(i));
        }
    }
}
