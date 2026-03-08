package day2;

class InputDate {
    private int dd = 20;
    private int mm = 2;
    private int yy = 2000;

    // Default Constructor
    public InputDate() {
        System.out.println("Default Constructor called");
    }

    // Full Parameterized Constructor
    public InputDate(int dd, int mm, int yy) {
        this.dd = dd;
        this.mm = mm;
        this.yy = yy;
    }

    // Parameterized Constructor
    public InputDate(int mm, int yy) {
        this.dd = 1; // Default to 1st of the month
        this.mm = mm;
        this.yy = yy;
    }

    // Setter method
    public void setMonth(int mm) {
        this.mm = mm;
    }

    // Getter Method
    public int getdd() {
        return dd;
    }

    // Display method
    public void display() {
        System.out.printf("%02d/%02d/%d%n", dd, mm, yy);
    }

    // Check leap year or not
    public void checkLeapYear() {
        if ((yy % 4 == 0 && yy % 100 != 0) || (yy % 400 == 0)) {
            System.out.println(yy + " is a Leap Year");
        } else {
            System.out.println(yy + " is NOT a Leap Year");
        }
    }
}

public class Date {
    public static void main(String[] args) {
        InputDate d1 = new InputDate();
        d1.display();
        d1.checkLeapYear();

        InputDate d2 = new InputDate(21, 3, 2001);
        d2.display();
        d2.checkLeapYear();

        InputDate d3 = new InputDate(12, 2024);
        d3.display();
        d3.checkLeapYear();

        d3.setMonth(11);
        d3.display();

        System.out.println("Day: " + d3.getdd());
    }

}