import functions.*;

public class Main {
    public static void main(String[] args) {
        // Создаем табулированную функцию для x^2 на интервале [-2, 3] с другими точками
        double[] values = {4, 1, 0, 1, 4, 9}; // x^2 в точках -2, -1, 0, 1, 2, 3
        TabulatedFunction function = new TabulatedFunction(-2, 3, values);
        
        System.out.println("Исходная функция (x^2 на [-2, 3]):");
        printFunctionInfo(function);
        
        // Проверяем значения функции в разных точках
        System.out.println("\nЗначения функции в разных точках:");
        double[] testPoints = {-3, -2, -1.5, -1, -0.5, 0, 0.5, 1, 1.5, 2, 2.5, 3, 4};
        for (double x : testPoints) {
            double y = function.getFunctionValue(x);
            System.out.printf("f(%.1f) = %s\n", x, Double.isNaN(y) ? "NaN" : String.format("%.2f", y));
        }
        
        // Изменяем точки
        System.out.println("\nПосле изменения точек:");
        function.setPointY(2, 0.5); // Меняем y в точке x=0 с 0 на 0.5
        function.setPoint(4, new FunctionPoint(1.7, 2.9)); // Меняем точку с индексом 4
        printFunctionInfo(function);
        
        // Добавляем точку
        System.out.println("\nПосле добавления точки (-0.7, 0.49):");
        function.addPoint(new FunctionPoint(-0.7, 0.49));
        printFunctionInfo(function);
        
        // Удаляем точку
        System.out.println("\nПосле удаления точки с индексом 1:");
        function.deletePoint(1);
        printFunctionInfo(function);
        
        // Проверяем значения после изменений
        System.out.println("\nЗначения после изменений:");
        for (double x : testPoints) {
            double y = function.getFunctionValue(x);
            System.out.printf("f(%.1f) = %s\n", x, Double.isNaN(y) ? "NaN" : String.format("%.2f", y));
        }
    }
    
    private static void printFunctionInfo(TabulatedFunction function) {
        System.out.printf("Область определения: [%.1f, %.1f]\n", 
            function.getLeftDomainBorder(), function.getRightDomainBorder());
        System.out.println("Точки функции:");
        for (int i = 0; i < function.getPointsCount(); i++) {
            FunctionPoint point = function.getPoint(i);
            System.out.printf("  (%5.1f; %6.2f)\n", point.getX(), point.getY());
        }
    }
}