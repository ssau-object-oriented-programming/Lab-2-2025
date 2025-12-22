import functions.TabulatedFunction;
import functions.FunctionPoint;

public class Main {
	public static void main(String[] args) {
		TabulatedFunction f = new TabulatedFunction(0.0, 2.0, new double[] { 0.0, 1.0, 4.0 });
		System.out
				.println("Границы области определения: " + f.getLeftDomainBorder() + " .. " + f.getRightDomainBorder());

		double[] testX = new double[] { -1.0, 0.0, 0.5, 1.0, 1.5, 2.0, 3.0 };
		for (double x : testX) {
			System.out.println("f(" + x + ") = " + f.getFunctionValue(x));
		}

		System.out.println("\nИзменим точку с индексом 1 (x=1) на (1;2)");
		f.setPoint(1, new FunctionPoint(1.0, 2.0));
		System.out.println("f(1) = " + f.getFunctionValue(1.0));

		System.out.println("\nДобавим новую точку (0.5;0.25)");
		f.addPoint(new FunctionPoint(0.5, 0.25));
		System.out.println("Новый счёт точек: " + f.getPointsCount());
		System.out.println("f(0.5) = " + f.getFunctionValue(0.5));

		System.out.println("\nУдалим точку с индексом 2");
		f.deletePoint(2);
		System.out.println("Новый счёт точек: " + f.getPointsCount());
	}
}
