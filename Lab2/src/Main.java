import functions.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("Функция y = sqrt(x + 5) на [-4, 4], 5 точек:");
        TabulatedFunction sqrtFunction = new TabulatedFunction(-4, 4, 5);

        for (int i = 0; i < sqrtFunction.getPointsCount(); i++) {
            double x = sqrtFunction.getPointX(i);
            sqrtFunction.setPointY(i, Math.sqrt(x + 5));
        }

        printPoints(sqrtFunction);

        // Тестовые точки
        double[] testPoints = {-6, -5, -4.5, -4, -2, 0, 1, 2.5, 3, 4, 5};
        System.out.println("\nзначения функции:");
        for (double x : testPoints) {
            double y = sqrtFunction.getFunctionValue(x);
            System.out.printf("f(%4.1f) = ", x);
            if (Double.isNaN(y)) System.out.println("не определена");
            else System.out.printf("%5.3f (точное: %5.3f)%n", y, Math.sqrt(x + 5));
        }

        System.out.println("\n   модификации   ");
        System.out.println("Изменяем точку [1] с (-2, 1.732) на (-1, 2.000)");
        sqrtFunction.setPoint(1, new FunctionPoint(-1, 2.0));

        System.out.println("Добавляем точку (7, 4.472)");
        sqrtFunction.addPoint(new FunctionPoint(7, Math.sqrt(20)));

        System.out.println("Удаляем точку с индексом 2");
        sqrtFunction.deletePoint(2);

        System.out.println("\nПосле изменений:");
        printPoints(sqrtFunction);

        System.out.println("\nГраницы: [" + sqrtFunction.getLeftDomainBorder() +
                ", " + sqrtFunction.getRightDomainBorder() + "]");
        System.out.println("Количество: " + sqrtFunction.getPointsCount());
    }

    static void printPoints(TabulatedFunction func) {
        for (int i = 0; i < func.getPointsCount(); i++) {
            System.out.printf("(%5.2f, %5.3f) ",
                    func.getPointX(i), func.getPointY(i));
        }
        System.out.println();
    }
}