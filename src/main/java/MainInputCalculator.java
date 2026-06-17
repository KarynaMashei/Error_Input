import java.util.Scanner;

public class MainInputCalculator {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        System.out.print("Enter first number >>>>");
        double a = scan.nextDouble();
        System.out.print("Enter second number >>>>");
        double b = scan.nextDouble();
        System.out.print("Enter action (+,-,*,/) >>>>");
        String action = scan.next();
        double res = 0;
        switch (action) {
            case "+": res = a + b; break;
            case "-": res = a - b; break;
            case "*": res = a * b; break;
            case "/": res = a / b; break;
            default: System.out.println("Unknown action");
        }
        System.out.println("res = " + res);
    }
}