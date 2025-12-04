import functions.*;

public class Main {
    
    public static void main(String[] args) {
        System.out.println(" ТЕСТИРОВАНИЕ ВСЕХ МЕТОДОВ TabulatedFunction \n");
        
        try {
            // 1. Тестирование всех методов
            testAllMethods();
            
            // 2. Тестирование исключений
            testExceptions();
            
            System.out.println("\n ВСЕ ТЕСТЫ ЗАВЕРШЕНЫ УСПЕШНО");
        } catch (Exception e) {
            System.err.println("\n ПРОИЗОШЛА ОШИБКА: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    public static void testAllMethods() {
        System.out.println("1. ТЕСТИРОВАНИЕ ВСЕХ МЕТОДОВ:");
        
        // Создание функции
        TabulatedFunction func = new TabulatedFunction(0.0, 10.0, 6);
        System.out.println("Создана функция из" + func.getPointsCount() + " точек");
        
        // Тестирование getPointX и getPointY (без форматирования для избежания ошибок)
        System.out.println("\nКоординаты начальных точек:");
        for (int i = 0; i < func.getPointsCount(); i++) {
            double x = func.getPointX(i);
            double y = func.getPointY(i);
            System.out.println("  Точка " + i + ": (" + x + ", " + y + ")");
        }
        
        // Тестирование setPointY
        System.out.println("\nИзменение Y координат:");
        for (int i = 0; i < func.getPointsCount(); i++) {
            double newY = i * i; // f(x) = x²
            func.setPointY(i, newY);
            System.out.println("  Точка " + i + ": Y изменен на " + newY);
        }
        
        // Тестирование getFunctionValue (после исправления должно работать)
        System.out.println("\nЗначения функции:");
        for (double x = 0.0; x <= 10.0; x += 2.0) {
            double value = func.getFunctionValue(x);
            System.out.println("  f(" + x + ") = " + value);
        }
        
        // Тестирование за пределами области определения
        System.out.println("\nЗа пределами области определения:");
        System.out.println("  f(-1.0) = " + func.getFunctionValue(-1.0));
        System.out.println("  f(11.0) = " + func.getFunctionValue(11.0));
        
        // Тестирование setPointX
        System.out.println("\nИзменение X координаты точки 2:");
        double oldX = func.getPointX(2);
        func.setPointX(2, 3.0);
        double newX = func.getPointX(2);
        System.out.println("  X изменен с " + oldX + " на " + newX);
        
        // Тестирование deletePoint
        System.out.println("\nУдаление точки с индексом 3:");
        int beforeDelete = func.getPointsCount();
        func.deletePoint(3);
        int afterDelete = func.getPointsCount();
        System.out.println("  Количество точек: " + beforeDelete + " -> " + afterDelete);
        
        // Тестирование addPoint с разными X
        System.out.println("\nДобавление новых точек:");
        func.addPoint(new FunctionPoint(1.5, 2.25));
        func.addPoint(new FunctionPoint(5.5, 30.25));
        func.addPoint(new FunctionPoint(8.5, 72.25));
        System.out.println("  Добавлено 3 точки, теперь точек: " + func.getPointsCount());
        
        // Вывод всех точек
        System.out.println("\nВсе точки функции:");
        for (int i = 0; i < func.getPointsCount(); i++) {
            FunctionPoint point = func.getPoint(i);
            System.out.println("  " + point.toString());
        }
        
        // Тестирование границ области определения
        System.out.println("\nГраницы области определения:");
        System.out.println("  Левая граница: " + func.getLeftDomainBorder());
        System.out.println("  Правая граница: " + func.getRightDomainBorder());
    }
    
    public static void testExceptions() {
        System.out.println("\n2. ТЕСТИРОВАНИЕ ИСКЛЮЧЕНИЙ:");
        
        // Тестирование конструкторов
        try {
            new TabulatedFunction(10.0, 5.0, 3);
            System.out.println("ОШИБКА: Конструктор не выбросил исключение при leftX > rightX");
        } catch (IllegalArgumentException e) {
            System.out.println(" Конструктор: " + e.getMessage());
        }
        
        // Тестирование неверных индексов
        TabulatedFunction func = new TabulatedFunction(0.0, 10.0, 3);
        int count = func.getPointsCount();
        System.out.println(" Создали функцию в диапазоне от " + func.getPointX(0) + " до " + func.getPointX(count - 1) + " c " + count + " точками");

        try {
            func.getPoint(10);
            System.out.println("ОШИБКА: getPoint(10) не выбросил исключение");
        } catch (IllegalArgumentException e) {
            System.out.println(" getPoint(10): " + e.getMessage());
        }
        
        try {
            func.setPointY(-1, 5.0);
            System.out.println("ОШИБКА: setPointY(-1, 5.0) не выбросил исключение");
        } catch (IllegalArgumentException e) {
            System.out.println(" setPointY(-1, 5.0): " + e.getMessage());
        }
        
        // Тестирование нарушения порядка точек
        try {
            func.setPointX(0, 5.0); // Пытаемся установить первую точку правее второй
            System.out.println("ОШИБКА: setPointX(0, 5.0) не выбросил исключение");
        } catch (IllegalArgumentException e) {
            System.out.println(" setPointX(0, 5.0): " + e.getMessage());
        }
    }
}