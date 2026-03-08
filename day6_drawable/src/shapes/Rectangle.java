package shapes;

public class Rectangle implements Drawable{
	
	double length;
	double breadth;
	
	public Rectangle(double length, double breadth) {
		this.length = length;
		this.breadth = breadth;
	}
	
	@Override
	public void draw() {
		
		System.out.println("Drawing Rectangle **************");
	}
	@Override
	public void area() {
		System.out.println("Area of the Rectangle : " + length*breadth);
		
	}

}
