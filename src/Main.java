import functions.FunctionPoint;
import functions.TabulatedFunction;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Тестирование табулированной функции ===\n");

        double[] sinValues = {0, 0.707, 1, 0.707, 0};
        TabulatedFunction sinFunc = new TabulatedFunction(0, Math.PI, sinValues);

        System.out.println("1. Функция sin(x) на [0, π]:");
        System.out.println("   Левая граница: " + sinFunc.getLeftDomainBorder());
        System.out.println("   Правая граница: " + sinFunc.getRightDomainBorder());
        System.out.println("   Количество точек: " + sinFunc.getPointsCount());

        // 2. Вычисление значений в разных точках
        System.out.println("\n2. Значения функции в различных точках:");
        double[] testPoints = {-0.5, 0, 0.5, 1.0, 2.0, 3.0, 4.0};
        for (double x : testPoints) {
            double value = sinFunc.getFunctionValue(x);
            System.out.printf("   f(%.2f) = ", x);
            if (Double.isNaN(value)) {
                System.out.println("не определено (вне области определения)");
            } else {
                System.out.printf("%.4f\n", value);
            }
        }

        System.out.println("\n3. Все точки функции:");
        for (int i = 0; i < sinFunc.getPointsCount(); i++) {
            FunctionPoint p = sinFunc.getPoint(i);
            System.out.printf("   [%d] (%.4f, %.4f)\n", i, p.getX(), p.getY());
        }

        System.out.println("\n4. Модификация точки с индексом 2:");
        sinFunc.setPointY(2, 0.9);
        System.out.println("   Новая точка [2]: " + sinFunc.getPointY(2));

        System.out.println("\n5. Добавление точки (2.5, 0.5):");
        sinFunc.addPoint(new FunctionPoint(2.5, 0.5));
        System.out.println("   Новое количество точек: " + sinFunc.getPointsCount());

        System.out.println("\n6. Удаление точки с индексом 1:");
        sinFunc.deletePoint(1);
        System.out.println("   Количество точек после удаления: " + sinFunc.getPointsCount());

        System.out.println("\n7. Финальный набор точек:");
        for (int i = 0; i < sinFunc.getPointsCount(); i++) {
            FunctionPoint p = sinFunc.getPoint(i);
            System.out.printf("   [%d] (%.4f, %.4f)\n", i, p.getX(), p.getY());
        }

        System.out.println("\n=== Тестирование завершено ===");
    }
}