package day2;

class Input {
    private int a, b;

    public Input(int a, int b) {
        this.a = a;
        this.b = b;
    }

    public void add() {
        System.out.println("Sum = " + (a + b));
    }

    public void sub() {
        System.out.println("Difference = " + (a - b));
    }

    public void mul() {
        System.out.println("Product = " + (a * b));
    }

    public void div() {
        System.out.println("Division = " + (a / b));
    }
}

public class Calculator {
    public static void main(String[] args) {
        Input c1 = new Input(10, 20);
        c1.add();
        c1.sub();
        c1.mul();
        c1.div();
    }
}