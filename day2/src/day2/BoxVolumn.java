package day2;

class Box {
    private float height = 10;
    private float weight = 10;
    private float depth = 10;
    public float volumn;

    public void display() {
        System.out.println("Height : " + height + "\nWeight : " + weight + "\nDepth : " + depth);
    }

    public void volumn() {
        volumn = height * weight * depth;
        System.out.println("Pirnt the vloumn of the Box : " + volumn);
    }

}

public class BoxVolumn {
    public static void main(String[] args) {
        Box b1 = new Box();
        b1.display();
        b1.volumn();
    }

}