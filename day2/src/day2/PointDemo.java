package day2;

class Point {
    private int x, y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void Display() {
        System.out.println("x" + x + "and" + "y" + y);
    }

    public void check() {
        if (x > 0 && y > 0) {
            System.out.println("I Quadrant");
        } else if (x > 0 && y < 0) {
            System.out.println("IV Quadrant");
        } else if (x < 0 && y > 0) {
            System.out.println("II Quadrant");
        } else {
            System.out.println("III Quadrant");
        }
    }
}

public class PointDemo {
    public static void main(String[] args) {
        Point p1 = new Point(10, 20);
        p1.Display();
        p1.check();
    }
}