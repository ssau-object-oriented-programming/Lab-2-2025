import functions.*;

import functions.*;

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testing tabulated function ===\n");
        
        //  f(x) = x^2 on interval [0, 5]
        double[] values = new double[6];
        for (int i = 0; i < 6; i++) {
            values[i] = i * i; // x^2
        }
        
        TabulatedFunction func = new TabulatedFunction(0, 5, values);
        
        System.out.println("Original function:");
        System.out.println("Left border: " + func.getLeftDomainBorder());
        System.out.println("Right border: " + func.getRightDomainBorder());
        System.out.println("Points count: " + func.getPointsCount());
        
        System.out.println("\nFunction points:");
        for (int i = 0; i < func.getPointsCount(); i++) {
            System.out.printf("(%.1f, %.1f) ", func.getPointX(i), func.getPointY(i));
        }
        
        System.out.println("\n\nFunction values:");
        double[] testPoints = {-1, 0, 0.5, 1, 2.5, 3, 4.5, 5, 6};
        for (double x : testPoints) {
            double y = func.getFunctionValue(x);
            System.out.printf("f(%.1f) = ", x);
            if (Double.isNaN(y)) {
                System.out.println("undefined (outside domain)");
            } else {
                System.out.printf("%.2f%n", y);
            }
        }
        
        System.out.println("\n=== Function modification ===\n");
        
        // Add point
        System.out.println("Add point (1.5, 2.25):");
        func.addPoint(new FunctionPoint(1.5, 2.25));
        System.out.println("New points:");
        for (int i = 0; i < func.getPointsCount(); i++) {
            System.out.printf("(%.1f, %.1f) ", func.getPointX(i), func.getPointY(i));
        }
        
        System.out.println("\n\nDelete point with index 2:");
        func.deletePoint(2);
        System.out.println("Points after deletion:");
        for (int i = 0; i < func.getPointsCount(); i++) {
            System.out.printf("(%.1f, %.1f) ", func.getPointX(i), func.getPointY(i));
        }
        
        System.out.println("\n\nChange y value at point with index 3:");
        func.setPointY(3, 20);
        System.out.println("Points after change:");
        for (int i = 0; i < func.getPointsCount(); i++) {
            System.out.printf("(%.1f, %.1f) ", func.getPointX(i), func.getPointY(i));
        }
        
        System.out.println("\n\nCheck interpolation:");
        System.out.printf("f(1.25) = %.2f%n", func.getFunctionValue(1.25));
        System.out.printf("f(2.75) = %.2f%n", func.getFunctionValue(2.75));
    }
}