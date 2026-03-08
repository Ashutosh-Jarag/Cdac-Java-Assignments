package day7_arithmaticException;

public class Main {
    public static void main(String[] args) {
        try {
            int n1 = Integer.parseInt(args[0]);
            int n2 = Integer.parseInt(args[1]);

            switch (args[2]) {
                case "+":
                    System.out.println("Addition: " + (n1 + n2));
                    break;
                case "-":
                    System.out.println("Subtraction: " + (n1 - n2));
                    break;
                case "x":
                    System.out.println("Multiplication: " + (n1 * n2));
                    break;
                case "/":
                    System.out.println("Division: " + (n1 / n2));
                    break;
                default:
                    System.out.println("Invalid operator!");
            }

        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Insufficient args: " + e);
        } catch (NumberFormatException e) {
            System.out.println("Invalid number: " + e);
        } catch (ArithmeticException e) {
            System.out.println("Math error: " + e);
        }
    }
}