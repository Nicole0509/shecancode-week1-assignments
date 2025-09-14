//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static double add(double a, double b) {
        return a + b;
    }

    public static double substract(double a, double b) {
        return a - b;
    }

    public static double multiply(double a, double b) {
        return a * b;
    }

    public static double divide(double a, double b) {
        if (b == 0) {
            return Double.NaN;
        }
        return a / b;
    }
    public static void main(String[] args) {

        System.out.println("A Simple Calculator!\n");

        double a=10.5;
        double b=2.5;

        System.out.println("Simple Calculator Results (single pair):");

        System.out.println(a + " + " + b + " = " + add(a,b));
        System.out.println(a + " - " + b + " = " + substract(a,b));
        System.out.println(a + " * " + b + " = " + multiply(a,b));

        if(Double.isNaN(divide(a,b))){
            System.out.println("Division by zero is not allowed");
        } else{
            System.out.println(a + " / " + b + " = " + divide(a,b));
        }

        System.out.println();

        double[][] pairs = {
                {20.5, 4.0},
                {5.0, 2.0},
                {15.0, 3.0},
                {7.5, 0.0}
        };

        System.out.println("Simple Calculator Results (multiple pairs):");

        for (double[] pair : pairs) {
            double x = pair[0];
            double y = pair[1];

            System.out.println(x + " + " + y + " = " + add(x, y));
            System.out.println(x + " - " + y + " = " + substract(x, y));
            System.out.println(x + " * " + y + " = " + multiply(x, y));

            if(Double.isNaN(divide(x, y))){
                System.out.println("Division by zero is not allowed");
            } else{
                System.out.println(x + " / " + y + " = " + divide(x, y));
            }

            System.out.println();
        }
    }
}