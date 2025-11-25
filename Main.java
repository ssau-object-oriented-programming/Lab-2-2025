import functions.FunctionPoint;
import functions.TabulatedFunction;

public class Main {
    public static void main(String[] args) {
        double[] data = {3, 4, 7, 18, 23};
        TabulatedFunction func = new TabulatedFunction(1, 5, data);

        System.out.println("f(0) = " + func.getFunctionValue(0));
        System.out.println("f(2.5) = " + func.getFunctionValue(2.5));

        System.out.println("Изначальные точки: ");
        showPoints(func);

        func.setPointY(1, 5);
        System.out.println("После смены Y:");
        showPoints(func);

        func.deletePoint(0);
        System.out.println("После удаления:");
        showPoints(func);

        func.addPoint(new FunctionPoint(3.7, 15));
        System.out.println("После добавления:");
        showPoints(func);
    }

    private static void showPoints(TabulatedFunction f) {
        for (int i = 1; i < f.getPointsCount(); i++) {
            double x = f.getPointX(i);
            double y = f.getPointY(i);
            System.out.println(" " + i + ": x=" + x + " y=" + y);
        }
    }
}